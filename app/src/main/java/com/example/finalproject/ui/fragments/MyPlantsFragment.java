package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.data.PlantEntity;
import com.example.finalproject.data.WateringHistoryEntity;
import com.example.finalproject.repository.PlantRepository;
import com.example.finalproject.ui.adapter.PlantAdapter;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MyPlantsFragment extends Fragment {
    private PlantRepository plantRepository;
    private PlantAdapter plantAdapter;
    private long userId = 1L;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_my_plants, container, false);

        if (getActivity() != null && getActivity().getIntent() != null) {
            userId = getActivity().getIntent().getLongExtra("user_id", 1L);
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewPlants);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        plantAdapter = new PlantAdapter(new PlantAdapter.OnPlantClickListener() {
            @Override
            public void onPlantClick(PlantEntity plant) {
                Bundle args = new Bundle();
                args.putLong("plant_id", plant.getPlantId());
                Navigation.findNavController(view).navigate(R.id.nav_plant_details, args);
            }

            @Override
            public void onWaterPlant(PlantEntity plant) {
                long currentTime = System.currentTimeMillis();
                long nextWatering = currentTime + (plant.getWateringFrequency() * 24L * 60L * 60L * 1000L);
                plant.setLastWateringDate(currentTime);
                plant.setNextWateringDate(nextWatering);
                plantRepository.updatePlant(plant);

                WateringHistoryEntity history = new WateringHistoryEntity(plant.getPlantId(), currentTime, "Watered from My Plants list");
                plantRepository.insertWateringHistory(history);

                Toast.makeText(getContext(), plant.getPlantName() + " marked as watered!", Toast.LENGTH_SHORT).show();
            }
        });

        recyclerView.setAdapter(plantAdapter);

        plantRepository.getAllPlants(userId).observe(getViewLifecycleOwner(), plants -> {
            if (plants != null) {
                plantAdapter.setPlants(plants);
            }
        });

        Button btnAddPlantHeader = view.findViewById(R.id.btnAddPlantHeader);
        btnAddPlantHeader.setOnClickListener(v -> Navigation.findNavController(v).navigate(R.id.nav_add_plant));

        FloatingActionButton fab = view.findViewById(R.id.fabAddPlant);
        fab.setOnClickListener(v -> Navigation.findNavController(v).navigate(R.id.nav_add_plant));

        return view;
    }
}

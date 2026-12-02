package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.finalproject.R;
import com.example.finalproject.data.PlantEntity;
import com.example.finalproject.data.WateringHistoryEntity;
import com.example.finalproject.repository.PlantRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PlantDetailsFragment extends Fragment {
    private PlantRepository plantRepository;
    private long plantId = -1L;
    private PlantEntity currentPlant;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_plant_details, container, false);

        if (getArguments() != null) {
            plantId = getArguments().getLong("plant_id", -1L);
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        ImageView ivDetailPlant = view.findViewById(R.id.ivDetailPlant);
        TextView tvDetailName = view.findViewById(R.id.tvDetailName);
        TextView tvDetailType = view.findViewById(R.id.tvDetailType);
        TextView tvDetailSchedule = view.findViewById(R.id.tvDetailSchedule);
        TextView tvDetailNextWatering = view.findViewById(R.id.tvDetailNextWatering);
        TextView tvDetailNotes = view.findViewById(R.id.tvDetailNotes);

        Button btnMarkWatered = view.findViewById(R.id.btnMarkWatered);
        Button btnOpenAiDiagnosis = view.findViewById(R.id.btnOpenAiDiagnosis);
        Button btnViewHistory = view.findViewById(R.id.btnViewHistory);
        Button btnDeletePlant = view.findViewById(R.id.btnDeletePlant);

        if (plantId != -1L) {
            plantRepository.getPlantById(plantId).observe(getViewLifecycleOwner(), plant -> {
                if (plant != null) {
                    currentPlant = plant;
                    tvDetailName.setText(plant.getPlantName());
                    tvDetailType.setText(plant.getPlantType());
                    tvDetailSchedule.setText("Water every " + plant.getWateringFrequency() + " days");

                    SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                    tvDetailNextWatering.setText("Next watering: " + sdf.format(new Date(plant.getNextWateringDate())));

                    if (plant.getNotes() != null && !plant.getNotes().isEmpty()) {
                        tvDetailNotes.setText("Notes: " + plant.getNotes());
                    } else {
                        tvDetailNotes.setText("Notes: None");
                    }

                    if (plant.getImagePath() != null && !plant.getImagePath().isEmpty()) {
                        Glide.with(this).load(plant.getImagePath()).into(ivDetailPlant);
                    }
                }
            });
        }

        btnMarkWatered.setOnClickListener(v -> {
            if (currentPlant != null) {
                long currentTime = System.currentTimeMillis();
                long nextWatering = currentTime + (currentPlant.getWateringFrequency() * 24L * 60L * 60L * 1000L);
                currentPlant.setLastWateringDate(currentTime);
                currentPlant.setNextWateringDate(nextWatering);
                plantRepository.updatePlant(currentPlant);

                WateringHistoryEntity history = new WateringHistoryEntity(currentPlant.getPlantId(), currentTime, "Marked watered from details");
                plantRepository.insertWateringHistory(history);

                Toast.makeText(getContext(), "Plant marked as watered!", Toast.LENGTH_SHORT).show();
            }
        });

        btnOpenAiDiagnosis.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putLong("plant_id", plantId);
            Navigation.findNavController(v).navigate(R.id.nav_ai_doctor, args);
        });

        btnViewHistory.setOnClickListener(v -> {
            Bundle args = new Bundle();
            args.putLong("plant_id", plantId);
            Navigation.findNavController(v).navigate(R.id.nav_history, args);
        });

        btnDeletePlant.setOnClickListener(v -> {
            if (currentPlant != null) {
                plantRepository.deletePlant(currentPlant);
                Toast.makeText(getContext(), "Plant deleted", Toast.LENGTH_SHORT).show();
                Navigation.findNavController(v).popBackStack();
            }
        });

        return view;
    }
}

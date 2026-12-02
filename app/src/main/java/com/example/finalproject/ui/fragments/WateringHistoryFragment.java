package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.repository.PlantRepository;
import com.example.finalproject.ui.adapter.WateringHistoryAdapter;

public class WateringHistoryFragment extends Fragment {
    private PlantRepository plantRepository;
    private WateringHistoryAdapter historyAdapter;
    private long plantId = -1L;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_watering_history, container, false);

        if (getArguments() != null) {
            plantId = getArguments().getLong("plant_id", -1L);
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewHistory);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        historyAdapter = new WateringHistoryAdapter();
        recyclerView.setAdapter(historyAdapter);

        if (plantId != -1L) {
            plantRepository.getHistoryForPlant(plantId).observe(getViewLifecycleOwner(), histories -> {
                if (histories != null) {
                    historyAdapter.setHistoryList(histories);
                }
            });
        } else {
            plantRepository.getAllHistory().observe(getViewLifecycleOwner(), histories -> {
                if (histories != null) {
                    historyAdapter.setHistoryList(histories);
                }
            });
        }

        return view;
    }
}

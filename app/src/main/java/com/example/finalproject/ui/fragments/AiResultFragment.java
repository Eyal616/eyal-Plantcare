package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.finalproject.R;

public class AiResultFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ai_result, container, false);

        TextView tvAiPlantName = view.findViewById(R.id.tvAiPlantName);
        TextView tvAiStatus = view.findViewById(R.id.tvAiStatus);
        TextView tvAiSymptoms = view.findViewById(R.id.tvAiSymptoms);
        TextView tvAiCauses = view.findViewById(R.id.tvAiCauses);
        TextView tvAiRecommendations = view.findViewById(R.id.tvAiRecommendations);
        TextView tvAiUncertainty = view.findViewById(R.id.tvAiUncertainty);
        Button btnReturnMain = view.findViewById(R.id.btnReturnMain);

        if (getArguments() != null) {
            String plantName = getArguments().getString("plant_name", "Unknown Plant");
            String status = getArguments().getString("status", "Needs attention");
            String symptoms = getArguments().getString("symptoms", "None");
            String causes = getArguments().getString("causes", "None");
            String recommendations = getArguments().getString("recommendations", "None");
            String uncertainty = getArguments().getString("uncertainty", "A photograph alone cannot confirm the exact cause.");

            tvAiPlantName.setText("Plant: " + plantName);
            tvAiStatus.setText("Status: " + status);
            tvAiSymptoms.setText("Visible Symptoms:\n- " + symptoms.replace(", ", "\n- "));
            tvAiCauses.setText("Possible Causes:\n- " + causes.replace(", ", "\n- "));
            tvAiRecommendations.setText("Recommendations:\n- " + recommendations.replace(". ", ".\n- "));
            tvAiUncertainty.setText("Note: " + uncertainty);
        }

        btnReturnMain.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.nav_dashboard);
        });

        return view;
    }
}

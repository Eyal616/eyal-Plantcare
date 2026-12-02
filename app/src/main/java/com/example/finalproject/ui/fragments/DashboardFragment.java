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
import com.example.finalproject.repository.PlantRepository;

public class DashboardFragment extends Fragment {
    private TextView tvWelcome, tvTotalPlantsCount, tvWateringNeededCount;
    private Button btnOpenAiDoctor;
    private PlantRepository plantRepository;
    private long userId = 1L;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        if (getActivity() != null && getActivity().getIntent() != null) {
            userId = getActivity().getIntent().getLongExtra("user_id", 1L);
            String userName = getActivity().getIntent().getStringExtra("user_name");
            tvWelcome = view.findViewById(R.id.tvWelcome);
            if (userName != null) {
                tvWelcome.setText("Welcome, " + userName + "!");
            }
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        tvTotalPlantsCount = view.findViewById(R.id.tvTotalPlantsCount);
        tvWateringNeededCount = view.findViewById(R.id.tvWateringNeededCount);
        btnOpenAiDoctor = view.findViewById(R.id.btnOpenAiDoctor);

        plantRepository.getPlantCount(userId).observe(getViewLifecycleOwner(), count -> {
            if (count != null) tvTotalPlantsCount.setText(String.valueOf(count));
        });

        plantRepository.getWateringNeededCount(userId, System.currentTimeMillis()).observe(getViewLifecycleOwner(), count -> {
            if (count != null) tvWateringNeededCount.setText(String.valueOf(count));
        });

        btnOpenAiDoctor.setOnClickListener(v -> {
            Navigation.findNavController(v).navigate(R.id.nav_ai_doctor);
        });

        return view;
    }
}

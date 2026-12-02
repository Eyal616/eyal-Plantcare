package com.example.finalproject.ui.fragments;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.finalproject.R;
import com.example.finalproject.data.PlantEntity;
import com.example.finalproject.repository.PlantRepository;
import com.google.android.material.textfield.TextInputEditText;

public class AddPlantFragment extends Fragment {
    private TextInputEditText etPlantName, etPlantType, etWateringFrequency, etNotes;
    private ImageView ivPlantPhoto;
    private PlantRepository plantRepository;
    private String selectedImagePath = "";
    private long userId = 1L;

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        selectedImagePath = uri.toString();
                        Glide.with(this).load(selectedImagePath).into(ivPlantPhoto);
                    }
                }
            }
    );

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add_plant, container, false);

        if (getActivity() != null && getActivity().getIntent() != null) {
            userId = getActivity().getIntent().getLongExtra("user_id", 1L);
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        etPlantName = view.findViewById(R.id.etPlantName);
        etPlantType = view.findViewById(R.id.etPlantType);
        etWateringFrequency = view.findViewById(R.id.etWateringFrequency);
        etNotes = view.findViewById(R.id.etNotes);
        ivPlantPhoto = view.findViewById(R.id.ivPlantPhoto);
        Button btnSelectPhoto = view.findViewById(R.id.btnSelectPhoto);
        Button btnSavePlant = view.findViewById(R.id.btnSavePlant);

        btnSelectPhoto.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
        });

        btnSavePlant.setOnClickListener(v -> {
            String name = etPlantName.getText() != null ? etPlantName.getText().toString().trim() : "";
            String type = etPlantType.getText() != null ? etPlantType.getText().toString().trim() : "";
            String freqStr = etWateringFrequency.getText() != null ? etWateringFrequency.getText().toString().trim() : "";
            String notes = etNotes.getText() != null ? etNotes.getText().toString().trim() : "";

            if (name.isEmpty() || type.isEmpty() || freqStr.isEmpty()) {
                Toast.makeText(getContext(), "Please fill in all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            int frequency = Integer.parseInt(freqStr);
            long currentTime = System.currentTimeMillis();
            long nextWatering = currentTime + (frequency * 24L * 60L * 60L * 1000L);

            PlantEntity plant = new PlantEntity(userId, name, type, selectedImagePath, frequency, currentTime, nextWatering, notes);
            plantRepository.insertPlant(plant, plantId -> {
                if (getActivity() != null) {
                    getActivity().runOnUiThread(() -> {
                        Toast.makeText(getContext(), "Plant added successfully!", Toast.LENGTH_SHORT).show();
                        Navigation.findNavController(view).popBackStack();
                    });
                }
            });
        });

        return view;
    }
}

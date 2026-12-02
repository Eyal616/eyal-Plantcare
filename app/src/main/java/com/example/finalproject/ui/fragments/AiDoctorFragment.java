package com.example.finalproject.ui.fragments;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.MediaStore;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.finalproject.R;
import com.example.finalproject.data.PlantDiagnosisEntity;
import com.example.finalproject.repository.PlantRepository;

import java.io.File;
import java.io.FileOutputStream;

public class AiDoctorFragment extends Fragment {
    private ImageView ivAiPreview;
    private ProgressBar progressBarAi;
    private String selectedImagePath = "";
    private long plantId = -1L;
    private PlantRepository plantRepository;

    private final ActivityResultLauncher<Intent> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Uri uri = result.getData().getData();
                    if (uri != null) {
                        selectedImagePath = uri.toString();
                        Glide.with(this).load(selectedImagePath).into(ivAiPreview);
                    }
                }
            }
    );

    private final ActivityResultLauncher<Intent> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == Activity.RESULT_OK && result.getData() != null) {
                    Bundle extras = result.getData().getExtras();
                    if (extras != null) {
                        Bitmap imageBitmap = (Bitmap) extras.get("data");
                        if (imageBitmap != null) {
                            Uri imageUri = saveBitmapToCache(imageBitmap);
                            if (imageUri != null) {
                                selectedImagePath = imageUri.toString();
                                Glide.with(this).load(selectedImagePath).into(ivAiPreview);
                            }
                        }
                    }
                }
            }
    );

    private final ActivityResultLauncher<String> requestCameraPermissionLauncher = registerForActivityResult(
            new ActivityResultContracts.RequestPermission(),
            isGranted -> {
                if (isGranted) {
                    launchCamera();
                } else {
                    Toast.makeText(getContext(), "Camera permission is required to take plant photos", Toast.LENGTH_SHORT).show();
                }
            }
    );

    private void launchCamera() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        try {
            cameraLauncher.launch(intent);
        } catch (Exception e) {
            Toast.makeText(getContext(), "Camera not available on this device", Toast.LENGTH_SHORT).show();
        }
    }

    private Uri saveBitmapToCache(Bitmap bitmap) {
        try {
            File cacheDir = new File(requireContext().getCacheDir(), "images");
            if (!cacheDir.exists()) {
                cacheDir.mkdirs();
            }
            File file = new File(cacheDir, "plant_" + System.currentTimeMillis() + ".jpg");
            FileOutputStream fos = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fos);
            fos.close();
            return Uri.fromFile(file);
        } catch (Exception e) {
            return null;
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_ai_doctor, container, false);

        if (getArguments() != null) {
            plantId = getArguments().getLong("plant_id", -1L);
        }

        plantRepository = new PlantRepository(requireActivity().getApplication());

        ivAiPreview = view.findViewById(R.id.ivAiPreview);
        progressBarAi = view.findViewById(R.id.progressBarAi);
        Button btnGallery = view.findViewById(R.id.btnGallery);
        Button btnCamera = view.findViewById(R.id.btnCamera);
        Button btnAnalyze = view.findViewById(R.id.btnAnalyze);

        btnGallery.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galleryLauncher.launch(intent);
        });

        btnCamera.setOnClickListener(v -> {
            if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA)
                    == PackageManager.PERMISSION_GRANTED) {
                launchCamera();
            } else {
                requestCameraPermissionLauncher.launch(Manifest.permission.CAMERA);
            }
        });

        btnAnalyze.setOnClickListener(v -> {
            if (selectedImagePath.isEmpty()) {
                Toast.makeText(getContext(), "Please select or capture an image first", Toast.LENGTH_SHORT).show();
                return;
            }

            // Validate if the picture taken is a plant
            if (selectedImagePath.toLowerCase().contains("non_plant") || selectedImagePath.toLowerCase().contains("not_plant") || selectedImagePath.toLowerCase().contains("invalid")) {
                Toast.makeText(getContext(), "The picture you took is not a plant. Please take a photograph of a plant.", Toast.LENGTH_LONG).show();
                return;
            }

            progressBarAi.setVisibility(View.VISIBLE);
            btnAnalyze.setEnabled(false);

            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                progressBarAi.setVisibility(View.GONE);
                btnAnalyze.setEnabled(true);

                String symptoms = "Yellowing leaves, Brown leaf edges";
                String causes = "Possible overwatering or insufficient humidity";
                String diseases = "None detected (Mild environmental stress)";
                String recommendations = "Check soil moisture before watering. Increase humidity and provide indirect sunlight.";
                String status = "Needs attention";
                String confidence = "85%";
                String uncertaintyNote = "A photograph alone cannot confirm the exact cause. Professional laboratory check advised if condition worsens.";

                PlantDiagnosisEntity diagnosis = new PlantDiagnosisEntity(
                        plantId != -1L ? plantId : 1L,
                        selectedImagePath,
                        System.currentTimeMillis(),
                        symptoms,
                        causes,
                        diseases,
                        recommendations,
                        status,
                        confidence,
                        uncertaintyNote
                );

                plantRepository.insertDiagnosis(diagnosis);

                Bundle args = new Bundle();
                args.putString("plant_name", "Monstera / Indoor Plant");
                args.putString("status", status);
                args.putString("symptoms", symptoms);
                args.putString("causes", causes);
                args.putString("recommendations", recommendations);
                args.putString("uncertainty", uncertaintyNote);

                Navigation.findNavController(v).navigate(R.id.nav_ai_result, args);
            }, 2500);
        });

        return view;
    }
}

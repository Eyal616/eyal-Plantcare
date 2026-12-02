package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.finalproject.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Locale;

public class TtsFragment extends Fragment implements TextToSpeech.OnInitListener {
    private TextToSpeech tts;
    private TextInputEditText etTtsText;
    private boolean isInitialized = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tts, container, false);

        tts = new TextToSpeech(getContext(), this);

        etTtsText = view.findViewById(R.id.etTtsText);
        Button btnPlay = view.findViewById(R.id.btnTtsPlay);
        Button btnPause = view.findViewById(R.id.btnTtsPause);
        Button btnStop = view.findViewById(R.id.btnTtsStop);

        btnPlay.setOnClickListener(v -> {
            if (isInitialized && etTtsText.getText() != null) {
                String text = etTtsText.getText().toString();
                tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "tts_utterance_id");
            } else {
                Toast.makeText(getContext(), "TextToSpeech not ready", Toast.LENGTH_SHORT).show();
            }
        });

        btnPause.setOnClickListener(v -> {
            if (isInitialized) {
                tts.stop();
                Toast.makeText(getContext(), "Paused / Stopped", Toast.LENGTH_SHORT).show();
            }
        });

        btnStop.setOnClickListener(v -> {
            if (isInitialized) {
                tts.stop();
            }
        });

        return view;
    }

    @Override
    public void onInit(int status) {
        if (status == TextToSpeech.SUCCESS) {
            int result = tts.setLanguage(Locale.ENGLISH);
            if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                Toast.makeText(getContext(), "Language not supported", Toast.LENGTH_SHORT).show();
            } else {
                isInitialized = true;
            }
        }
    }

    @Override
    public void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}

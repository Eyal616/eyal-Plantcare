package com.example.finalproject.ui.fragments;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.finalproject.R;
import com.example.finalproject.util.NotificationHelper;

public class TimerFragment extends Fragment {
    private TextView tvTimerDisplay;
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 300000; // 5 minutes default
    private boolean timerRunning = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_timer, container, false);

        tvTimerDisplay = view.findViewById(R.id.tvTimerDisplay);
        Button btnStart = view.findViewById(R.id.btnTimerStart);
        Button btnPause = view.findViewById(R.id.btnTimerPause);
        Button btnReset = view.findViewById(R.id.btnTimerReset);

        updateTimerText();

        btnStart.setOnClickListener(v -> {
            if (!timerRunning) {
                startTimer();
            }
        });

        btnPause.setOnClickListener(v -> {
            if (timerRunning) {
                pauseTimer();
            }
        });

        btnReset.setOnClickListener(v -> {
            resetTimer();
        });

        return view;
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                timerRunning = false;
                tvTimerDisplay.setText("00:00");
                Toast.makeText(getContext(), "Timer Finished! Plant care session complete.", Toast.LENGTH_LONG).show();
                if (getContext() != null) {
                    NotificationHelper.showNotification(getContext(), "PlantCare Timer", "Countdown finished! Time to check your plants.", 999);
                }
            }
        }.start();

        timerRunning = true;
    }

    private void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerRunning = false;
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        timerRunning = false;
        timeLeftInMillis = 300000;
        updateTimerText();
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;
        String timeLeftFormatted = String.format(java.util.Locale.getDefault(), "%02d:%02d", minutes, seconds);
        tvTimerDisplay.setText(timeLeftFormatted);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}

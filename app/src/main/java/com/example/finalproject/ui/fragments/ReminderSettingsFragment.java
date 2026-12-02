package com.example.finalproject.ui.fragments;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Switch;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.finalproject.R;
import com.example.finalproject.receiver.WateringAlarmReceiver;

public class ReminderSettingsFragment extends Fragment {
    private Switch switchReminders;
    private Button btnSaveReminders;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_reminder_settings, container, false);

        switchReminders = view.findViewById(R.id.switchReminders);
        btnSaveReminders = view.findViewById(R.id.btnSaveReminders);

        btnSaveReminders.setOnClickListener(v -> {
            boolean enabled = switchReminders.isChecked();
            if (enabled) {
                scheduleAlarm();
                Toast.makeText(getContext(), "Watering reminders enabled", Toast.LENGTH_SHORT).show();
            } else {
                cancelAlarm();
                Toast.makeText(getContext(), "Watering reminders disabled", Toast.LENGTH_SHORT).show();
            }
        });

        return view;
    }

    private void scheduleAlarm() {
        AlarmManager alarmManager = (AlarmManager) requireContext().getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(getContext(), WateringAlarmReceiver.class);
        intent.putExtra("plant_name", "Your Plants");
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                getContext(),
                100,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );

        if (alarmManager != null) {
            long triggerTime = System.currentTimeMillis() + (24 * 60 * 60 * 1000L); // 24 hours later
            alarmManager.setRepeating(
                    AlarmManager.RTC_WAKEUP,
                    triggerTime,
                    AlarmManager.INTERVAL_DAY,
                    pendingIntent
            );
        }
    }

    private void cancelAlarm() {
        AlarmManager alarmManager = (AlarmManager) requireContext().getSystemService(Context.ALARM_SERVICE);
        Intent intent = new Intent(getContext(), WateringAlarmReceiver.class);
        PendingIntent pendingIntent = PendingIntent.getBroadcast(
                getContext(),
                100,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        if (alarmManager != null) {
            alarmManager.cancel(pendingIntent);
        }
    }
}

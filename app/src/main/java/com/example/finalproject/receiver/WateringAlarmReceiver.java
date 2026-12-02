package com.example.finalproject.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import com.example.finalproject.util.NotificationHelper;

public class WateringAlarmReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String plantName = intent.getStringExtra("plant_name");
        if (plantName == null) {
            plantName = "Your Plant";
        }
        NotificationHelper.showNotification(
                context,
                "Plant Care Reminder",
                plantName + " needs watering today!",
                (int) System.currentTimeMillis()
        );
    }
}

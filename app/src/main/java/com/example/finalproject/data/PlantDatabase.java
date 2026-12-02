package com.example.finalproject.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {UserEntity.class, PlantEntity.class, WateringHistoryEntity.class, ReminderEntity.class, PlantDiagnosisEntity.class}, version = 1, exportSchema = false)
public abstract class PlantDatabase extends RoomDatabase {
    private static volatile PlantDatabase INSTANCE;

    public abstract UserDao userDao();
    public abstract PlantDao plantDao();
    public abstract WateringHistoryDao wateringHistoryDao();
    public abstract ReminderDao reminderDao();
    public abstract PlantDiagnosisDao plantDiagnosisDao();

    public static PlantDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (PlantDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    PlantDatabase.class, "plant_care_database")
                            .fallbackToDestructiveMigration()
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}

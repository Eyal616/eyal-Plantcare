package com.example.finalproject.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ReminderDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertReminder(ReminderEntity reminder);

    @Update
    void updateReminder(ReminderEntity reminder);

    @Query("SELECT * FROM reminders WHERE plantId = :plantId LIMIT 1")
    LiveData<ReminderEntity> getReminderForPlant(long plantId);

    @Query("SELECT * FROM reminders WHERE isEnabled = 1")
    List<ReminderEntity> getActiveRemindersList();
}

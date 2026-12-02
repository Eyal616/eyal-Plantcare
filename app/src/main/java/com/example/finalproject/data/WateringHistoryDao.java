package com.example.finalproject.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface WateringHistoryDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertHistory(WateringHistoryEntity history);

    @Query("SELECT * FROM watering_history WHERE plantId = :plantId ORDER BY wateringDate DESC")
    LiveData<List<WateringHistoryEntity>> getHistoryForPlant(long plantId);

    @Query("SELECT * FROM watering_history ORDER BY wateringDate DESC")
    LiveData<List<WateringHistoryEntity>> getAllHistory();
}

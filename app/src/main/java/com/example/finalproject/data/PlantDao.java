package com.example.finalproject.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlantDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertPlant(PlantEntity plant);

    @Update
    void updatePlant(PlantEntity plant);

    @Delete
    void deletePlant(PlantEntity plant);

    @Query("SELECT * FROM plants WHERE userId = :userId ORDER BY plantName ASC")
    LiveData<List<PlantEntity>> getAllPlants(long userId);

    @Query("SELECT * FROM plants WHERE plantId = :plantId LIMIT 1")
    LiveData<PlantEntity> getPlantById(long plantId);

    @Query("SELECT * FROM plants WHERE userId = :userId AND nextWateringDate <= :currentTime")
    LiveData<List<PlantEntity>> getPlantsNeedingWater(long userId, long currentTime);

    @Query("SELECT COUNT(*) FROM plants WHERE userId = :userId")
    LiveData<Integer> getPlantCount(long userId);

    @Query("SELECT COUNT(*) FROM plants WHERE userId = :userId AND nextWateringDate <= :currentTime")
    LiveData<Integer> getWateringNeededCount(long userId, long currentTime);
}

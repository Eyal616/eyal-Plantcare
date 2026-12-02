package com.example.finalproject.data;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PlantDiagnosisDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    long insertDiagnosis(PlantDiagnosisEntity diagnosis);

    @Query("SELECT * FROM plant_diagnoses WHERE plantId = :plantId ORDER BY diagnosisDate DESC")
    LiveData<List<PlantDiagnosisEntity>> getDiagnosesForPlant(long plantId);

    @Query("SELECT * FROM plant_diagnoses WHERE diagnosisId = :diagnosisId LIMIT 1")
    LiveData<PlantDiagnosisEntity> getDiagnosisById(long diagnosisId);
}

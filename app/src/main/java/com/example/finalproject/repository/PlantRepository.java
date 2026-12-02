package com.example.finalproject.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.finalproject.data.PlantDao;
import com.example.finalproject.data.PlantDatabase;
import com.example.finalproject.data.PlantDiagnosisDao;
import com.example.finalproject.data.PlantDiagnosisEntity;
import com.example.finalproject.data.PlantEntity;
import com.example.finalproject.data.ReminderDao;
import com.example.finalproject.data.ReminderEntity;
import com.example.finalproject.data.WateringHistoryDao;
import com.example.finalproject.data.WateringHistoryEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PlantRepository {
    private final PlantDao plantDao;
    private final WateringHistoryDao wateringHistoryDao;
    private final ReminderDao reminderDao;
    private final PlantDiagnosisDao plantDiagnosisDao;
    private final ExecutorService executorService;

    public PlantRepository(Application application) {
        PlantDatabase database = PlantDatabase.getInstance(application);
        plantDao = database.plantDao();
        wateringHistoryDao = database.wateringHistoryDao();
        reminderDao = database.reminderDao();
        plantDiagnosisDao = database.plantDiagnosisDao();
        executorService = Executors.newFixedThreadPool(4);
    }

    public LiveData<List<PlantEntity>> getAllPlants(long userId) {
        return plantDao.getAllPlants(userId);
    }

    public LiveData<PlantEntity> getPlantById(long plantId) {
        return plantDao.getPlantById(plantId);
    }

    public LiveData<Integer> getPlantCount(long userId) {
        return plantDao.getPlantCount(userId);
    }

    public LiveData<Integer> getWateringNeededCount(long userId, long currentTime) {
        return plantDao.getWateringNeededCount(userId, currentTime);
    }

    public void insertPlant(PlantEntity plant, OnPlantInsertedCallback callback) {
        executorService.execute(() -> {
            long id = plantDao.insertPlant(plant);
            if (callback != null) {
                callback.onInserted(id);
            }
        });
    }

    public void updatePlant(PlantEntity plant) {
        executorService.execute(() -> plantDao.updatePlant(plant));
    }

    public void deletePlant(PlantEntity plant) {
        executorService.execute(() -> plantDao.deletePlant(plant));
    }

    public void insertWateringHistory(WateringHistoryEntity history) {
        executorService.execute(() -> wateringHistoryDao.insertHistory(history));
    }

    public LiveData<List<WateringHistoryEntity>> getHistoryForPlant(long plantId) {
        return wateringHistoryDao.getHistoryForPlant(plantId);
    }

    public LiveData<List<WateringHistoryEntity>> getAllHistory() {
        return wateringHistoryDao.getAllHistory();
    }

    public void insertReminder(ReminderEntity reminder) {
        executorService.execute(() -> reminderDao.insertReminder(reminder));
    }

    public LiveData<ReminderEntity> getReminderForPlant(long plantId) {
        return reminderDao.getReminderForPlant(plantId);
    }

    public void insertDiagnosis(PlantDiagnosisEntity diagnosis) {
        executorService.execute(() -> plantDiagnosisDao.insertDiagnosis(diagnosis));
    }

    public LiveData<List<PlantDiagnosisEntity>> getDiagnosesForPlant(long plantId) {
        return plantDiagnosisDao.getDiagnosesForPlant(plantId);
    }

    public interface OnPlantInsertedCallback {
        void onInserted(long plantId);
    }
}

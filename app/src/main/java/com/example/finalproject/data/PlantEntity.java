package com.example.finalproject.data;

import androidx.annotation.NonNull;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "plants")
public class PlantEntity {
    @PrimaryKey(autoGenerate = true)
    private long plantId;

    private long userId;

    @NonNull
    private String plantName;

    @NonNull
    private String plantType;

    private String imagePath;
    
    private int wateringFrequency; // in days
    
    private long lastWateringDate; // timestamp
    
    private long nextWateringDate; // timestamp
    
    private String notes;

    public PlantEntity(long userId, @NonNull String plantName, @NonNull String plantType, 
                       String imagePath, int wateringFrequency, long lastWateringDate, 
                       long nextWateringDate, String notes) {
        this.userId = userId;
        this.plantName = plantName;
        this.plantType = plantType;
        this.imagePath = imagePath;
        this.wateringFrequency = wateringFrequency;
        this.lastWateringDate = lastWateringDate;
        this.nextWateringDate = nextWateringDate;
        this.notes = notes;
    }

    public long getPlantId() { return plantId; }
    public void setPlantId(long plantId) { this.plantId = plantId; }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    @NonNull
    public String getPlantName() { return plantName; }
    public void setPlantName(@NonNull String plantName) { this.plantName = plantName; }

    @NonNull
    public String getPlantType() { return plantType; }
    public void setPlantType(@NonNull String plantType) { this.plantType = plantType; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public int getWateringFrequency() { return wateringFrequency; }
    public void setWateringFrequency(int wateringFrequency) { this.wateringFrequency = wateringFrequency; }

    public long getLastWateringDate() { return lastWateringDate; }
    public void setLastWateringDate(long lastWateringDate) { this.lastWateringDate = lastWateringDate; }

    public long getNextWateringDate() { return nextWateringDate; }
    public void setNextWateringDate(long nextWateringDate) { this.nextWateringDate = nextWateringDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

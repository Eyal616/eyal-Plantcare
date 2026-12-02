package com.example.finalproject.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "watering_history")
public class WateringHistoryEntity {
    @PrimaryKey(autoGenerate = true)
    private long historyId;
    private long plantId;
    private long wateringDate;
    private String notes;

    public WateringHistoryEntity(long plantId, long wateringDate, String notes) {
        this.plantId = plantId;
        this.wateringDate = wateringDate;
        this.notes = notes;
    }

    public long getHistoryId() { return historyId; }
    public void setHistoryId(long historyId) { this.historyId = historyId; }

    public long getPlantId() { return plantId; }
    public void setPlantId(long plantId) { this.plantId = plantId; }

    public long getWateringDate() { return wateringDate; }
    public void setWateringDate(long wateringDate) { this.wateringDate = wateringDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}

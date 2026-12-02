package com.example.finalproject.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "reminders")
public class ReminderEntity {
    @PrimaryKey(autoGenerate = true)
    private long reminderId;
    private long plantId;
    private long reminderTime;
    private boolean isEnabled;

    public ReminderEntity(long plantId, long reminderTime, boolean isEnabled) {
        this.plantId = plantId;
        this.reminderTime = reminderTime;
        this.isEnabled = isEnabled;
    }

    public long getReminderId() { return reminderId; }
    public void setReminderId(long reminderId) { this.reminderId = reminderId; }

    public long getPlantId() { return plantId; }
    public void setPlantId(long plantId) { this.plantId = plantId; }

    public long getReminderTime() { return reminderTime; }
    public void setReminderTime(long reminderTime) { this.reminderTime = reminderTime; }

    public boolean isEnabled() { return isEnabled; }
    public void setEnabled(boolean enabled) { isEnabled = enabled; }
}

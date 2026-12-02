package com.example.finalproject.data;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "plant_diagnoses")
public class PlantDiagnosisEntity {
    @PrimaryKey(autoGenerate = true)
    private long diagnosisId;
    private long plantId;
    private String imagePath;
    private long diagnosisDate;
    private String visibleSymptoms; // comma separated or json
    private String possibleCauses;
    private String possibleDiseases;
    private String recommendations;
    private String overallStatus;
    private String confidence;
    private String uncertaintyNote;

    public PlantDiagnosisEntity(long plantId, String imagePath, long diagnosisDate, 
                                String visibleSymptoms, String possibleCauses, String possibleDiseases, 
                                String recommendations, String overallStatus, String confidence, String uncertaintyNote) {
        this.plantId = plantId;
        this.imagePath = imagePath;
        this.diagnosisDate = diagnosisDate;
        this.visibleSymptoms = visibleSymptoms;
        this.possibleCauses = possibleCauses;
        this.possibleDiseases = possibleDiseases;
        this.recommendations = recommendations;
        this.overallStatus = overallStatus;
        this.confidence = confidence;
        this.uncertaintyNote = uncertaintyNote;
    }

    public long getDiagnosisId() { return diagnosisId; }
    public void setDiagnosisId(long diagnosisId) { this.diagnosisId = diagnosisId; }

    public long getPlantId() { return plantId; }
    public void setPlantId(long plantId) { this.plantId = plantId; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public long getDiagnosisDate() { return diagnosisDate; }
    public void setDiagnosisDate(long diagnosisDate) { this.diagnosisDate = diagnosisDate; }

    public String getVisibleSymptoms() { return visibleSymptoms; }
    public void setVisibleSymptoms(String visibleSymptoms) { this.visibleSymptoms = visibleSymptoms; }

    public String getPossibleCauses() { return possibleCauses; }
    public void setPossibleCauses(String possibleCauses) { this.possibleCauses = possibleCauses; }

    public String getPossibleDiseases() { return possibleDiseases; }
    public void setPossibleDiseases(String possibleDiseases) { this.possibleDiseases = possibleDiseases; }

    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }

    public String getOverallStatus() { return overallStatus; }
    public void setOverallStatus(String overallStatus) { this.overallStatus = overallStatus; }

    public String getConfidence() { return confidence; }
    public void setConfidence(String confidence) { this.confidence = confidence; }

    public String getUncertaintyNote() { return uncertaintyNote; }
    public void setUncertaintyNote(String uncertaintyNote) { this.uncertaintyNote = uncertaintyNote; }
}

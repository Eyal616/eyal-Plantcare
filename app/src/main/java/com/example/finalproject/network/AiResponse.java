package com.example.finalproject.network;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AiResponse {
    @SerializedName("plant_name")
    private String plantName;

    @SerializedName("overall_status")
    private String overallStatus;

    @SerializedName("visible_symptoms")
    private List<String> visibleSymptoms;

    @SerializedName("possible_causes")
    private List<String> possibleCauses;

    @SerializedName("possible_diseases")
    private List<String> possibleDiseases;

    @SerializedName("recommendations")
    private List<String> recommendations;

    @SerializedName("confidence")
    private String confidence;

    @SerializedName("uncertainty_note")
    private String uncertaintyNote;

    public String getPlantName() { return plantName; }
    public String getOverallStatus() { return overallStatus; }
    public List<String> getVisibleSymptoms() { return visibleSymptoms; }
    public List<String> getPossibleCauses() { return possibleCauses; }
    public List<String> getPossibleDiseases() { return possibleDiseases; }
    public List<String> getRecommendations() { return recommendations; }
    public String getConfidence() { return confidence; }
    public String getUncertaintyNote() { return uncertaintyNote; }
}

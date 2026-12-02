package com.example.finalproject.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.finalproject.R;
import com.example.finalproject.data.PlantEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class PlantAdapter extends RecyclerView.Adapter<PlantAdapter.PlantViewHolder> {
    private List<PlantEntity> plantList = new ArrayList<>();
    private final OnPlantClickListener listener;

    public interface OnPlantClickListener {
        void onPlantClick(PlantEntity plant);
        void onWaterPlant(PlantEntity plant);
    }

    public PlantAdapter(OnPlantClickListener listener) {
        this.listener = listener;
    }

    public void setPlants(List<PlantEntity> plants) {
        this.plantList = plants;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_plant, parent, false);
        return new PlantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlantViewHolder holder, int position) {
        PlantEntity plant = plantList.get(position);
        holder.tvPlantName.setText(plant.getPlantName());
        holder.tvPlantType.setText(plant.getPlantType());

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String nextWateringStr = sdf.format(new Date(plant.getNextWateringDate()));
        holder.tvNextWatering.setText("Next watering: " + nextWateringStr);

        if (plant.getImagePath() != null && !plant.getImagePath().isEmpty()) {
            Glide.with(holder.itemView.getContext())
                    .load(plant.getImagePath())
                    .placeholder(R.drawable.ic_launcher_foreground)
                    .into(holder.ivPlant);
        } else {
            holder.ivPlant.setImageResource(R.drawable.ic_launcher_foreground);
        }

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onPlantClick(plant);
        });

        holder.btnWater.setOnClickListener(v -> {
            if (listener != null) listener.onWaterPlant(plant);
        });
    }

    @Override
    public int getItemCount() {
        return plantList.size();
    }

    static class PlantViewHolder extends RecyclerView.ViewHolder {
        ImageView ivPlant;
        TextView tvPlantName, tvPlantType, tvNextWatering, btnWater;

        public PlantViewHolder(@NonNull View itemView) {
            super(itemView);
            ivPlant = itemView.findViewById(R.id.ivPlant);
            tvPlantName = itemView.findViewById(R.id.tvPlantName);
            tvPlantType = itemView.findViewById(R.id.tvPlantType);
            tvNextWatering = itemView.findViewById(R.id.tvNextWatering);
            btnWater = itemView.findViewById(R.id.btnWater);
        }
    }
}

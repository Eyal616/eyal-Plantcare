package com.example.finalproject.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.R;
import com.example.finalproject.data.WateringHistoryEntity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class WateringHistoryAdapter extends RecyclerView.Adapter<WateringHistoryAdapter.HistoryViewHolder> {
    private List<WateringHistoryEntity> historyList = new ArrayList<>();

    public void setHistoryList(List<WateringHistoryEntity> historyList) {
        this.historyList = historyList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HistoryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new HistoryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoryViewHolder holder, int position) {
        WateringHistoryEntity history = historyList.get(position);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());
        holder.tvHistoryDate.setText("Watered on: " + sdf.format(new Date(history.getWateringDate())));
        if (history.getNotes() != null && !history.getNotes().isEmpty()) {
            holder.tvHistoryNotes.setText("Notes: " + history.getNotes());
            holder.tvHistoryNotes.setVisibility(View.VISIBLE);
        } else {
            holder.tvHistoryNotes.setVisibility(View.GONE);
        }
    }

    @Override
    public int getItemCount() {
        return historyList.size();
    }

    static class HistoryViewHolder extends RecyclerView.ViewHolder {
        TextView tvHistoryDate, tvHistoryNotes;

        public HistoryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvHistoryDate = itemView.findViewById(R.id.tvHistoryDate);
            tvHistoryNotes = itemView.findViewById(R.id.tvHistoryNotes);
        }
    }
}

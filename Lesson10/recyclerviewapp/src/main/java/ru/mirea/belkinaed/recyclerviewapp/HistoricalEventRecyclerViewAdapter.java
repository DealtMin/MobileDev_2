package ru.mirea.belkinaed.recyclerviewapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class HistoricalEventRecyclerViewAdapter extends RecyclerView.Adapter<HistoricalEventViewHolder> {
    private final List<HistoricalEvent> events;

    public HistoricalEventRecyclerViewAdapter(List<HistoricalEvent> events) {
        this.events = events;
    }

    @NonNull
    @Override
    public HistoricalEventViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Context context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.event_item_view, parent, false);
        return new HistoricalEventViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull HistoricalEventViewHolder holder, int position) {
        HistoricalEvent event = events.get(position);
        holder.getImageView().setImageResource(event.getImageResId());
        holder.getTextViewTitle().setText(event.getTitle());
        holder.getTextViewDate().setText(event.getDate());
        holder.getTextViewDescription().setText(event.getDescription());
    }

    @Override
    public int getItemCount() {
        return events.size();
    }
}

package ru.mirea.belkinaed.recyclerviewapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class HistoricalEventViewHolder extends RecyclerView.ViewHolder {
    private final ImageView imageView;
    private final TextView textViewTitle;
    private final TextView textViewDate;
    private final TextView textViewDescription;

    public HistoricalEventViewHolder(@NonNull View itemView) {
        super(itemView);
        this.imageView = itemView.findViewById(R.id.imageViewEvent);
        this.textViewTitle = itemView.findViewById(R.id.textViewTitle);
        this.textViewDate = itemView.findViewById(R.id.textViewDate);
        this.textViewDescription = itemView.findViewById(R.id.textViewDescription);
    }

    public ImageView getImageView() {
        return imageView;
    }

    public TextView getTextViewTitle() {
        return textViewTitle;
    }

    public TextView getTextViewDate() {
        return textViewDate;
    }

    public TextView getTextViewDescription() {
        return textViewDescription;
    }
}

package ru.mirea.belkinaed.recipeheaven.presentation;

import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import ru.mirea.belkinaed.recipeheaven.R;
import ru.mirea.belkinaed.recipeheaven.domain.models.Recipe;

public class RecipeViewHolder extends RecyclerView.ViewHolder {
    private final TextView recipeNameView;
    private final TextView recipeTypeView;
    private final TextView recipeStepsView;

    public RecipeViewHolder(@NonNull View itemView) {
        super(itemView);
        this.recipeNameView = itemView.findViewById(R.id.tvRecipeName);
        this.recipeTypeView = itemView.findViewById(R.id.tvRecipeType);
        this.recipeStepsView = itemView.findViewById(R.id.tvRecipeSteps);
    }

    public void bind(Recipe item) {
        recipeNameView.setText(item.getName());
        recipeTypeView.setText(item.getType());
        recipeStepsView.setText(item.getSteps());
    }
}

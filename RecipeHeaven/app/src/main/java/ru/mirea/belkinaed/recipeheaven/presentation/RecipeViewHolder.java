package ru.mirea.belkinaed.recipeheaven.presentation;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.squareup.picasso.Picasso;

import ru.mirea.belkinaed.recipeheaven.R;
import ru.mirea.belkinaed.recipeheaven.domain.models.Recipe;

public class RecipeViewHolder extends RecyclerView.ViewHolder {
    private final TextView recipeNameView;
    private final TextView recipeTypeView;
    private final TextView recipeStepsView;
    private final ImageView recipeImageView;

    public RecipeViewHolder(@NonNull View itemView) {
        super(itemView);
        this.recipeNameView = itemView.findViewById(R.id.tvRecipeName);
        this.recipeTypeView = itemView.findViewById(R.id.tvRecipeType);
        this.recipeStepsView = itemView.findViewById(R.id.tvRecipeSteps);
        this.recipeImageView = itemView.findViewById(R.id.ivRecipeImage);
    }

    public void bind(Recipe item) {
        recipeNameView.setText(item.getName());
        recipeTypeView.setText(item.getType());
        recipeStepsView.setText(item.getSteps());

        String imageUrl = item.getImageUrl();
        if (imageUrl != null && !imageUrl.trim().isEmpty()) {
            recipeImageView.setVisibility(View.VISIBLE);
            Picasso.get()
                    .load(imageUrl)
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(recipeImageView);
        } else {
            recipeImageView.setVisibility(View.GONE);
        }
    }
}

package ru.mirea.belkinaed.recipeheaven.data.storage.models;

public class Recipe {
    private int id;
    private String name;
    private String weaterType;
    private String steps;
    private String imageUrl;

    public Recipe(int id, String name, String type, String steps) {
        this(id, name, type, steps, null);
    }

    public Recipe(int id, String name, String type, String steps, String imageUrl) {
        this.id = id;
        this.name = name;
        this.weaterType = type;
        this.steps = steps;
        this.imageUrl = imageUrl;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSteps() {
        return steps;
    }

    public String getType() {
        return weaterType;
    }

    public String getImageUrl() {
        return imageUrl;
    }
}

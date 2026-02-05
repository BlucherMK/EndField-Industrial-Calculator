package model;

import java.util.ArrayList;
import java.util.List;

public class Machine {
    public String name;
    public double powerDrain;
    public List<Recipe> recipes = new ArrayList<>();

    public Machine(String name, double powerDrain) {
        this.name = name;
        this.powerDrain = powerDrain;
    }

    public void addRecipe(Recipe r) { recipes.add(r); }

    @Override
    public String toString() { return name; }
}
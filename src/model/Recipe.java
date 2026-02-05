package model;

import java.util.HashMap;
import java.util.Map;

public class Recipe {
    public String name;
    public double baseTime;
    public int outputAmount;
    
    public Map<String, Integer> ingredients = new HashMap<>(); 

    public Recipe(String name, double baseTime, int outputAmount) {
        this.name = name;
        this.baseTime = baseTime;
        this.outputAmount = outputAmount;
    }

    public void addIngredient(String name, int amount) {
        this.ingredients.put(name, amount);
    }

    @Override
    public String toString() {
        return name;
    }
}
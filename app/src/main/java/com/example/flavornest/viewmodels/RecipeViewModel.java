package com.example.flavornest.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.flavornest.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class RecipeViewModel extends ViewModel {

    private final MutableLiveData<List<Recipe>> recipeList = new MutableLiveData<>(new ArrayList<>());

    public LiveData<List<Recipe>> getRecipes() {
        return recipeList;
    }

    public void addRecipe(Recipe recipe) {
        List<Recipe> currentList = recipeList.getValue();
        if (currentList != null) {
            currentList.add(recipe);
            recipeList.setValue(currentList);
        }
    }

    public void updateRecipe(int index, Recipe updatedRecipe) {
        List<Recipe> currentList = recipeList.getValue();
        if (currentList != null && index >= 0 && index < currentList.size()) {
            currentList.set(index, updatedRecipe);
            recipeList.setValue(currentList);
        }
    }

    public void removeRecipe(int index) {
        List<Recipe> currentList = recipeList.getValue();
        if (currentList != null && index >= 0 && index < currentList.size()) {
            currentList.remove(index);
            recipeList.setValue(currentList);
        }
    }

    public void loadDummyRecipes() {
        List<Recipe> dummyRecipes = new ArrayList<>();
        dummyRecipes.add(new Recipe("Chicken Biryani", "Spicy and flavorful rice dish", "45 mins", null));
        dummyRecipes.add(new Recipe("Pasta Alfredo", "Creamy Italian pasta", "25 mins", null));
        dummyRecipes.add(new Recipe("Paneer Butter Masala", "Rich Indian curry with paneer", "30 mins", null));
        dummyRecipes.add(new Recipe("Veg Burger", "Delicious veggie patty burger", "20 mins", null));
        dummyRecipes.add(new Recipe("Caesar Salad", "Classic salad with dressing", "15 mins", null));
        recipeList.setValue(dummyRecipes);
    }
}

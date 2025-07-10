package com.example.flavornest.utils;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.HashSet;
import java.util.Set;

public class SavedRecipeManager {
    private static final String PREFS_NAME = "saved_recipes_prefs";
    private static final String KEY_SAVED_RECIPES = "saved_recipes";

    public static void saveRecipe(Context context, String recipeName) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> savedRecipes = new HashSet<>(getSavedRecipes(context));
        savedRecipes.add(recipeName);
        prefs.edit().putStringSet(KEY_SAVED_RECIPES, savedRecipes).apply();
    }

    public static void unsaveRecipe(Context context, String recipeName) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> savedRecipes = new HashSet<>(getSavedRecipes(context));
        savedRecipes.remove(recipeName);
        prefs.edit().putStringSet(KEY_SAVED_RECIPES, savedRecipes).apply();
    }

    public static Set<String> getSavedRecipes(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        return prefs.getStringSet(KEY_SAVED_RECIPES, new HashSet<>());
    }

    public static boolean isRecipeSaved(Context context, String recipeName) {
        return getSavedRecipes(context).contains(recipeName);
    }
}

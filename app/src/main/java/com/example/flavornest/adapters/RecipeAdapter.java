package com.example.flavornest.adapters;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.flavornest.R;
import com.example.flavornest.RecipeDetailActivity;
import com.example.flavornest.models.Recipe;
import com.example.flavornest.utils.SavedRecipeManager;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecipeAdapter extends RecyclerView.Adapter<RecipeAdapter.ViewHolder> {

    private final Context context;
    private List<Recipe> recipeList;
    private final boolean isFromSavedSection;

    public RecipeAdapter(Context context, List<Recipe> recipeList, boolean isFromSavedSection) {
        this.context = context;
        this.recipeList = recipeList;
        this.isFromSavedSection = isFromSavedSection;
    }

    public void updateList(List<Recipe> newList) {
        this.recipeList = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public RecipeAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_recipe, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecipeAdapter.ViewHolder holder, int position) {
        Recipe recipe = recipeList.get(position);

        holder.name.setText(recipe.getName());
        holder.time.setText("⏱ " + recipe.getTime());
        holder.desc.setText(recipe.getDescription());

        Uri imageUri = recipe.getImageUri();
        if (imageUri != null) {
            Glide.with(context)
                    .load(imageUri)
                    .placeholder(R.drawable.baseline_restaurant_24)
                    .into(holder.image);
        } else {
            holder.image.setImageResource(R.drawable.baseline_restaurant_24);
        }

        // If from saved section, just show filled icon and disable saving
        if (isFromSavedSection) {
            holder.saveIcon.setImageResource(R.drawable.ic_bookmark_filled);
            holder.saveIcon.setEnabled(false); // Disable interaction
        } else {
            // Show current state
            if (SavedRecipeManager.isRecipeSaved(context, recipe.getName())) {
                holder.saveIcon.setImageResource(R.drawable.ic_bookmark_filled);
            } else {
                holder.saveIcon.setImageResource(R.drawable.ic_bookmark_outline);
            }

            holder.saveIcon.setOnClickListener(v -> {
                if (SavedRecipeManager.isRecipeSaved(context, recipe.getName())) {
                    SavedRecipeManager.unsaveRecipe(context, recipe.getName());
                    holder.saveIcon.setImageResource(R.drawable.ic_bookmark_outline);
                    Toast.makeText(context, "Removed from saved", Toast.LENGTH_SHORT).show();
                } else {
                    SavedRecipeManager.saveRecipe(context, recipe.getName());
                    holder.saveIcon.setImageResource(R.drawable.ic_bookmark_filled);
                    Toast.makeText(context, "Saved", Toast.LENGTH_SHORT).show();
                }
            });
        }

        // Open detail activity
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, RecipeDetailActivity.class);
            intent.putExtra("recipe", recipe);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return recipeList.size();
    }

    // Static category methods
    public static List<Recipe> getIndianRecipes(Context context) {
        return Arrays.asList(
                new Recipe("Butter Chicken", "Creamy spiced chicken", "45 min", getUri(context, R.drawable.butter_chicken)),
                new Recipe("Paneer Tikka", "Grilled marinated paneer", "30 min", getUri(context, R.drawable.paneer_tikka)),
                new Recipe("Masala Dosa", "Stuffed South Indian crepe", "25 min", getUri(context, R.drawable.masala_dosa)),
                new Recipe("Chole Bhature", "Spicy chickpeas & fried bread", "40 min", getUri(context, R.drawable.chole_bhature)),
                new Recipe("Veg Biryani", "Fragrant rice with vegetables", "35 min", getUri(context, R.drawable.biryani))
        );
    }

    public static List<Recipe> getItalianRecipes(Context context) {
        return Arrays.asList(
                new Recipe("Margherita Pizza", "Classic tomato cheese pizza", "25 min", getUri(context, R.drawable.margherita_pizza)),
                new Recipe("Fettuccine Alfredo", "Creamy white sauce pasta", "30 min", getUri(context, R.drawable.fettuccine)),
                new Recipe("Lasagna", "Layered pasta with meat sauce", "50 min", getUri(context, R.drawable.lasagna)),
                new Recipe("Caprese Salad", "Tomato, mozzarella, and basil", "10 min", getUri(context, R.drawable.caprese)),
                new Recipe("Spaghetti Bolognese", "Spaghetti with meat sauce", "35 min", getUri(context, R.drawable.spaghetti))
        );
    }

    public static List<Recipe> getMexicanRecipes(Context context) {
        return Arrays.asList(
                new Recipe("Tacos", "Spiced filling in corn tortillas", "20 min", getUri(context, R.drawable.tacos)),
                new Recipe("Quesadilla", "Cheesy grilled tortilla", "15 min", getUri(context, R.drawable.quesadilla)),
                new Recipe("Burrito", "Stuffed wrap with rice & beans", "25 min", getUri(context, R.drawable.burrito)),
                new Recipe("Nachos", "Loaded tortilla chips", "10 min", getUri(context, R.drawable.nachos)),
                new Recipe("Enchiladas", "Rolled tortillas with sauce", "30 min", getUri(context, R.drawable.enchiladas))
        );
    }

    public static List<Recipe> getChineseRecipes(Context context) {
        return Arrays.asList(
                new Recipe("Fried Rice", "Stir-fried rice with veggies", "20 min", getUri(context, R.drawable.fried_rice)),
                new Recipe("Kung Pao Chicken", "Spicy stir-fried chicken", "25 min", getUri(context, R.drawable.kung_pao)),
                new Recipe("Spring Rolls", "Crispy vegetable rolls", "15 min", getUri(context, R.drawable.spring_rolls)),
                new Recipe("Chow Mein", "Stir-fried noodles", "20 min", getUri(context, R.drawable.chow_mein)),
                new Recipe("Sweet and Sour Pork", "Pork in tangy sauce", "30 min", getUri(context, R.drawable.sweet_sour_pork))
        );
    }

    public static List<Recipe> getAmericanRecipes(Context context) {
        return Arrays.asList(
                new Recipe("Cheeseburger", "Grilled beef patty with cheese", "20 min", getUri(context, R.drawable.burger)),
                new Recipe("Hot Dog", "Grilled sausage in bun", "10 min", getUri(context, R.drawable.hotdog)),
                new Recipe("Mac & Cheese", "Classic creamy pasta", "25 min", getUri(context, R.drawable.mac_cheese)),
                new Recipe("BBQ Dish", "Smoky BBQ grilled meal", "45 min", getUri(context, R.drawable.bbq_ribs)),
                new Recipe("Caesar Salad", "Crisp romaine with dressing", "15 min", getUri(context, R.drawable.caesar_salad))
        );
    }

    private static Uri getUri(Context context, int resId) {
        return Uri.parse("android.resource://" + context.getPackageName() + "/" + resId);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, desc, time;
        ImageView image;
        ImageButton saveIcon;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.recipe_name);
            desc = itemView.findViewById(R.id.recipe_description);
            time = itemView.findViewById(R.id.recipe_time);
            image = itemView.findViewById(R.id.recipe_image);
            saveIcon = itemView.findViewById(R.id.save_button);
        }
    }
}

package com.example.flavornest;

import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.flavornest.data.RecipeDataProvider;
import com.example.flavornest.models.Recipe;

public class RecipeDetailActivity extends AppCompatActivity {

    private TextView name, time, desc, ingredients, instructions;
    private ImageView image;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recipe_detail);

        name = findViewById(R.id.detail_name);
        time = findViewById(R.id.detail_time);
        desc = findViewById(R.id.detail_description);
        image = findViewById(R.id.detail_image);
        ingredients = findViewById(R.id.detail_ingredients);
        instructions = findViewById(R.id.detail_instructions);

        Recipe recipe = getIntent().getParcelableExtra("recipe");

        if (recipe != null) {
            name.setText(recipe.getName());
            time.setText(recipe.getTime());
            desc.setText(recipe.getDescription());

            if (recipe.getImageUri() != null) {
                image.setImageURI(recipe.getImageUri());
            } else {
                image.setImageResource(R.drawable.baseline_restaurant_24);
            }

            // 🔄 Get ingredients & steps from shared data class
            RecipeDataProvider.RecipeDetail detail = RecipeDataProvider.getDetailsFor(recipe.getName());
            if (detail != null) {
                ingredients.setText(detail.ingredients);
                instructions.setText(detail.instructions);
            } else {
                ingredients.setText("Ingredients coming soon...");
                instructions.setText("Instructions will be available shortly.");
            }
        }
    }
}

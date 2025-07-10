package com.example.flavornest.fragments;

import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.flavornest.Category;
import com.example.flavornest.CategoryAdapter;
import com.example.flavornest.R;
import com.example.flavornest.adapters.RecipeAdapter;
import com.example.flavornest.models.Recipe;

import java.util.Arrays;
import java.util.List;

public class HomeFragment extends Fragment {

    private RecyclerView categoryRecyclerView, featuredRecyclerView;
    private ImageView bannerImage;
    private int currentBannerIndex = 0;
    private final int[] bannerImages = {
            R.drawable.banner1,
            R.drawable.banner2,
            R.drawable.banner3,
            R.drawable.banner
    };

    private final Handler bannerHandler = new Handler();
    private final Runnable bannerRunnable = new Runnable() {
        @Override
        public void run() {
            currentBannerIndex = (currentBannerIndex + 1) % bannerImages.length;
            if (bannerImage != null) {
                bannerImage.setImageResource(bannerImages[currentBannerIndex]);
                bannerHandler.postDelayed(this, 3000);
            }
        }
    };

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        categoryRecyclerView = view.findViewById(R.id.categoryRecyclerView);
        featuredRecyclerView = view.findViewById(R.id.featuredRecyclerView);
        bannerImage = view.findViewById(R.id.bannerImage);

        setupRecyclerViews();
        startBannerRotation();

        return view;
    }

    private void setupRecyclerViews() {
        categoryRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        featuredRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        List<Category> categories = Arrays.asList(
                new Category("Indian", R.drawable.biryani),
                new Category("Italian", R.drawable.lasagna),
                new Category("Mexican", R.drawable.tacos),
                new Category("Chinese", R.drawable.fried_rice),
                new Category("American", R.drawable.burger)
        );

        // Handle category click
        CategoryAdapter.OnCategoryClickListener listener = categoryName -> {
            List<Recipe> recipes = getRecipesByCuisine(categoryName);
            featuredRecyclerView.setAdapter(new RecipeAdapter(requireContext(), recipes, false));
        };

        categoryRecyclerView.setAdapter(new CategoryAdapter(requireContext(), categories, listener));

        // Load Indian recipes by default
        featuredRecyclerView.setAdapter(new RecipeAdapter(requireContext(), RecipeAdapter.getIndianRecipes(requireContext()), false));
    }

    private List<Recipe> getRecipesByCuisine(String category) {
        switch (category) {
            case "Indian":
                return RecipeAdapter.getIndianRecipes(requireContext());
            case "Italian":
                return RecipeAdapter.getItalianRecipes(requireContext());
            case "Mexican":
                return RecipeAdapter.getMexicanRecipes(requireContext());
            case "Chinese":
                return RecipeAdapter.getChineseRecipes(requireContext());
            case "American":
                return RecipeAdapter.getAmericanRecipes(requireContext());
            default:
                return RecipeAdapter.getIndianRecipes(requireContext());
        }
    }

    private void startBannerRotation() {
        if (bannerImage != null && bannerImages.length > 0) {
            bannerImage.setImageResource(bannerImages[currentBannerIndex]);
            bannerHandler.postDelayed(bannerRunnable, 3000);
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        bannerHandler.removeCallbacks(bannerRunnable);
    }
}

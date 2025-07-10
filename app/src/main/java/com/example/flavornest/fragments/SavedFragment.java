package com.example.flavornest.fragments;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.example.flavornest.R;
import com.example.flavornest.adapters.RecipeAdapter;
import com.example.flavornest.models.Recipe;
import com.example.flavornest.utils.SavedRecipeManager;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SavedFragment extends Fragment {

    private RecyclerView recyclerView;
    private TextView emptyMessage;
    private RecipeAdapter adapter;

    public SavedFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_saved, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.savedRecyclerView);
        emptyMessage = view.findViewById(R.id.emptyMessage);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        Set<String> savedNames = SavedRecipeManager.getSavedRecipes(requireContext());

        // ✅ Convert saved names to actual Recipe objects
        List<Recipe> savedRecipes = getSavedRecipeObjects(savedNames);

        if (savedRecipes.isEmpty()) {
            emptyMessage.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
        } else {
            emptyMessage.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            adapter = new RecipeAdapter(requireContext(), savedRecipes, true); // ✅ correct constructor
            recyclerView.setAdapter(adapter);
        }
    }

    private List<Recipe> getSavedRecipeObjects(Set<String> savedNames) {
        Set<String> nameSet = new HashSet<>(savedNames); // For fast lookup
        List<Recipe> allRecipes = new ArrayList<>();

        allRecipes.addAll(RecipeAdapter.getIndianRecipes(requireContext()));
        allRecipes.addAll(RecipeAdapter.getItalianRecipes(requireContext()));
        allRecipes.addAll(RecipeAdapter.getMexicanRecipes(requireContext()));
        allRecipes.addAll(RecipeAdapter.getChineseRecipes(requireContext()));
        allRecipes.addAll(RecipeAdapter.getAmericanRecipes(requireContext()));

        List<Recipe> matched = new ArrayList<>();
        for (Recipe recipe : allRecipes) {
            if (nameSet.contains(recipe.getName())) {
                matched.add(recipe);
            }
        }

        return matched;
    }
}

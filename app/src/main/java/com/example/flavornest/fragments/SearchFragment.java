package com.example.flavornest.fragments;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.flavornest.R;
import com.example.flavornest.adapters.RecipeAdapter;
import com.example.flavornest.models.Recipe;

import java.util.ArrayList;
import java.util.List;

public class SearchFragment extends Fragment {

    private EditText searchInput;
    private RecyclerView recyclerView;
    private RecipeAdapter recipeAdapter;
    private final List<Recipe> fullRecipeList = new ArrayList<>();

    public SearchFragment() {}

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        searchInput = view.findViewById(R.id.search_input);
        recyclerView = view.findViewById(R.id.searchRecycler);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        recipeAdapter = new RecipeAdapter(requireContext(), new ArrayList<Recipe>(), false); // or true

        recyclerView.setAdapter(recipeAdapter);

        loadLocalRecipes();
        recipeAdapter.updateList(fullRecipeList);

        searchInput.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterRecipes(s.toString());
            }

            @Override public void afterTextChanged(Editable s) {}
        });
    }

    private void loadLocalRecipes() {
        fullRecipeList.clear();
        fullRecipeList.addAll(RecipeAdapter.getIndianRecipes(requireContext()));
        fullRecipeList.addAll(RecipeAdapter.getItalianRecipes(requireContext()));
        fullRecipeList.addAll(RecipeAdapter.getMexicanRecipes(requireContext()));
        fullRecipeList.addAll(RecipeAdapter.getChineseRecipes(requireContext()));
        fullRecipeList.addAll(RecipeAdapter.getAmericanRecipes(requireContext()));
    }

    private void filterRecipes(String text) {
        List<Recipe> filtered = new ArrayList<>();
        for (Recipe recipe : fullRecipeList) {
            if (recipe.getName().toLowerCase().contains(text.toLowerCase())) {
                filtered.add(recipe);
            }
        }
        recipeAdapter.updateList(filtered);
    }
}

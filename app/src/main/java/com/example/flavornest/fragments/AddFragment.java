package com.example.flavornest.fragments;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.example.flavornest.models.Recipe;
import com.example.flavornest.viewmodels.RecipeViewModel;


import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import com.example.flavornest.R;

import java.io.IOException;

public class AddFragment extends Fragment {

    private static final int PICK_IMAGE_REQUEST = 1;
    private RecipeViewModel recipeViewModel;


    private ImageView imagePreview;
    private Uri imageUri;

    public AddFragment() {}

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_add, container, false);
        recipeViewModel = new ViewModelProvider(requireActivity()).get(RecipeViewModel.class);


        EditText name = view.findViewById(R.id.edit_recipe_name);
        EditText description = view.findViewById(R.id.edit_description);
        EditText time = view.findViewById(R.id.edit_time);
        Button submit = view.findViewById(R.id.btn_submit);
        Button pickImage = view.findViewById(R.id.btn_pick_image);
        imagePreview = view.findViewById(R.id.image_preview);

        pickImage.setOnClickListener(v -> openImageChooser());

        submit.setOnClickListener(v -> {
            String recipeName = name.getText().toString();
            String recipeDesc = description.getText().toString();
            String recipeTime = time.getText().toString();
            if (!recipeName.isEmpty()) {
                Recipe newRecipe = new Recipe(recipeName, recipeDesc, recipeTime, imageUri);
                recipeViewModel.addRecipe(newRecipe);
                Toast.makeText(getContext(), "Recipe added!", Toast.LENGTH_SHORT).show();
            }


            // For now, just display a toast
            Toast.makeText(getContext(), "Recipe Added:\n" + recipeName, Toast.LENGTH_SHORT).show();
        });

        return view;
    }

    private void openImageChooser() {
        Intent intent = new Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE_REQUEST);
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode,
                                 @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE_REQUEST &&
                resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(
                        getActivity().getContentResolver(), imageUri);
                imagePreview.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}

package com.example.flavornest;

import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class EditProfileActivity extends AppCompatActivity {

    private EditText nameInput, bioInput, emailInput;
    private ImageView profileImage;
    private Button saveButton;
    private Uri imageUri;
    private SharedPreferences prefs;

    private String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        profileImage = findViewById(R.id.editProfileImage);
        nameInput = findViewById(R.id.editName);
        emailInput = findViewById(R.id.editEmail);
        bioInput = findViewById(R.id.editBio);
        saveButton = findViewById(R.id.saveProfileButton);

        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            finish();
            return;
        }

        uid = currentUser.getUid();
        prefs = getSharedPreferences("user_profile_" + uid, MODE_PRIVATE);

        loadProfile();

        profileImage.setOnClickListener(v -> pickImage());

        saveButton.setOnClickListener(v -> saveProfile());
    }

    private void loadProfile() {
        nameInput.setText(prefs.getString("name", ""));
        emailInput.setText(prefs.getString("email", ""));
        bioInput.setText(prefs.getString("bio", ""));

        String uriString = prefs.getString("image_uri", null);

        if (uriString != null && !uriString.isEmpty()) {
            imageUri = Uri.parse(uriString);
            Glide.with(this)
                    .load(imageUri)
                    .placeholder(R.drawable.ic_profile)
                    .error(R.drawable.ic_profile)
                    .into(profileImage);
        } else {
            profileImage.setImageResource(R.drawable.ic_profile);
        }
    }

    private final ActivityResultLauncher<Intent> imagePickerLauncher =
            registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    imageUri = result.getData().getData();
                    Glide.with(this)
                            .load(imageUri)
                            .placeholder(R.drawable.ic_profile)
                            .error(R.drawable.ic_profile)
                            .into(profileImage);
                }
            });

    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        imagePickerLauncher.launch(intent);
    }

    private void saveProfile() {
        String name = nameInput.getText().toString().trim();
        String email = emailInput.getText().toString().trim();
        String bio = bioInput.getText().toString().trim();

        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("bio", bio);

        if (imageUri != null) {
            editor.putString("image_uri", imageUri.toString());
        }

        editor.apply();

        Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show();
        finish(); // Go back to ProfileFragment
    }
}

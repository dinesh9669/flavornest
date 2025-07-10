package com.example.flavornest;

import android.content.*;
import android.net.Uri;
import android.os.Bundle;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class EditProfileActivity extends AppCompatActivity {

    private EditText nameInput, bioInput, emailInput;
    private ImageView profileImage;
    private Button saveButton;
    private Uri imageUri;
    private static final int PICK_IMAGE = 101;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        profileImage = findViewById(R.id.editProfileImage);
        nameInput = findViewById(R.id.editName);
        emailInput = findViewById(R.id.editEmail);
        bioInput = findViewById(R.id.editBio);
        saveButton = findViewById(R.id.saveProfileButton);

        prefs = getSharedPreferences("user_profile", MODE_PRIVATE);

        loadProfile();

        profileImage.setOnClickListener(v -> pickImage());

        saveButton.setOnClickListener(v -> saveProfile());
    }

    private void loadProfile() {
        nameInput.setText(prefs.getString("name", ""));
        emailInput.setText(prefs.getString("email", ""));
        bioInput.setText(prefs.getString("bio", ""));
        String uriString = prefs.getString("image_uri", null);

        if (uriString != null) {
            imageUri = Uri.parse(uriString);
            Glide.with(this).load(imageUri).into(profileImage);
        }
    }

    private void pickImage() {
        Intent intent = new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            imageUri = data.getData();
            Glide.with(this).load(imageUri).into(profileImage);
        }
    }

    private void saveProfile() {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("name", nameInput.getText().toString().trim());
        editor.putString("email", emailInput.getText().toString().trim());
        editor.putString("bio", bioInput.getText().toString().trim());

        if (imageUri != null) {
            editor.putString("image_uri", imageUri.toString());
        }

        editor.apply();
        Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show();
        finish();
    }
}

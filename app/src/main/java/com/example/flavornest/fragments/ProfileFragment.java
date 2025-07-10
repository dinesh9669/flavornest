package com.example.flavornest.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.flavornest.EditProfileActivity;
import com.example.flavornest.LoginActivity;
import com.example.flavornest.R;
import com.google.android.gms.auth.api.signin.*;
import com.google.firebase.auth.*;

public class ProfileFragment extends Fragment {

    private ImageView profileImage;
    private TextView userName, userEmail, userBio;
    private Switch darkModeSwitch;

    private SharedPreferences prefs;
    private SharedPreferences themePrefs;
    private GoogleSignInClient googleSignInClient;

    private String uid;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        profileImage = view.findViewById(R.id.profileImage);
        userName = view.findViewById(R.id.userName);
        userEmail = view.findViewById(R.id.userEmail);
        userBio = view.findViewById(R.id.userBio);
        Button editProfileButton = view.findViewById(R.id.editProfileButton);
        Button logoutButton = view.findViewById(R.id.logoutButton);
        LinearLayout savedRecipes = view.findViewById(R.id.savedRecipesSection);
        darkModeSwitch = view.findViewById(R.id.darkModeSwitch);

        // Setup Google Sign-In Client
        GoogleSignInOptions gso = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
                .requestIdToken(getString(R.string.default_web_client_id))
                .requestEmail()
                .build();

        googleSignInClient = GoogleSignIn.getClient(requireContext(), gso);

        // Get current user UID for user-specific data
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            startActivity(new Intent(getActivity(), LoginActivity.class));
            requireActivity().finish();
            return;
        }

        uid = currentUser.getUid();
        prefs = requireActivity().getSharedPreferences("user_profile_" + uid, Context.MODE_PRIVATE);
        themePrefs = requireActivity().getSharedPreferences("settings", Context.MODE_PRIVATE);

        loadProfile();

        boolean isDarkMode = themePrefs.getBoolean("dark_mode", false);
        darkModeSwitch.setChecked(isDarkMode);

        darkModeSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            themePrefs.edit().putBoolean("dark_mode", isChecked).apply();
            AppCompatDelegate.setDefaultNightMode(
                    isChecked ? AppCompatDelegate.MODE_NIGHT_YES : AppCompatDelegate.MODE_NIGHT_NO
            );
            requireActivity().recreate();
        });

        editProfileButton.setOnClickListener(v -> {
            startActivity(new Intent(getActivity(), EditProfileActivity.class));
        });

        logoutButton.setOnClickListener(v -> {
            // Do not clear user data on logout

            // Sign out from Firebase and Google
            FirebaseAuth.getInstance().signOut();
            googleSignInClient.signOut().addOnCompleteListener(task -> {
                Intent intent = new Intent(getActivity(), LoginActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                requireActivity().finish();



    });
        });

        savedRecipes.setOnClickListener(v -> {
            Toast.makeText(getActivity(), "Saved recipes feature coming soon!", Toast.LENGTH_SHORT).show();
        });
    }

    private void loadProfile() {
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            userName.setText("Guest");
            userEmail.setText("Not logged in");
            profileImage.setImageResource(R.drawable.ic_profile);
            return;
        }

        String uid = currentUser.getUid();
        SharedPreferences prefs = requireActivity().getSharedPreferences("user_profile_" + uid, Context.MODE_PRIVATE);

        // Try to get saved values
        String name = prefs.getString("name", null);
        String email = prefs.getString("email", null);
        String bio = prefs.getString("bio", "Add your bio here...");
        String imageUri = prefs.getString("image_uri", null);

        // If null, fall back to Firebase user info
        if (name == null) name = currentUser.getDisplayName();
        if (email == null) email = currentUser.getEmail();

        userName.setText(name != null ? name : "User Name");
        userEmail.setText(email != null ? email : "user@example.com");
        userBio.setText(bio);

        if (imageUri != null) {
            // Custom saved image
            Glide.with(this)
                    .load(Uri.parse(imageUri))
                    .placeholder(R.drawable.ic_profile)
                    .into(profileImage);
        } else if (currentUser.getPhotoUrl() != null) {
            // Firebase/Google photo
            Glide.with(this)
                    .load(currentUser.getPhotoUrl())
                    .placeholder(R.drawable.ic_profile)
                    .into(profileImage);
        } else {
            profileImage.setImageResource(R.drawable.ic_profile);
        }
    }



    @Override
    public void onResume() {
        super.onResume();
        loadProfile(); // Reload profile when returning from edit screen
    }
}



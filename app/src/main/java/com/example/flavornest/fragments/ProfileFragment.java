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
import androidx.fragment.app.Fragment;

import com.bumptech.glide.Glide;
import com.example.flavornest.EditProfileActivity;
import com.example.flavornest.R;

public class ProfileFragment extends Fragment {

    private ImageView profileImage;
    private TextView userName, userEmail, userBio;
    private SharedPreferences prefs;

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

        prefs = requireActivity().getSharedPreferences("user_profile", Context.MODE_PRIVATE);

        loadProfile();

        editProfileButton.setOnClickListener(v ->
                startActivity(new Intent(getActivity(), EditProfileActivity.class)));
    }

    private void loadProfile() {
        String name = prefs.getString("name", "User Name");
        String email = prefs.getString("email", "user@example.com");
        String bio = prefs.getString("bio", "Add your bio here...");
        String imageUri = prefs.getString("image_uri", null);

        userName.setText(name);
        userEmail.setText(email);
        userBio.setText(bio);

        if (imageUri != null) {
            Glide.with(this).load(Uri.parse(imageUri)).into(profileImage);
        } else {
            profileImage.setImageResource(R.drawable.ic_profile);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        loadProfile(); // reload when returning from edit
    }
}

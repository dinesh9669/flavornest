package com.example.flavornest;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.flavornest.fragments.HomeFragment;
import com.example.flavornest.fragments.ProfileFragment;
import com.example.flavornest.fragments.SavedFragment;
import com.example.flavornest.fragments.SearchFragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;
    private final Map<Integer, Fragment> fragmentMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Optional: Check user again here as safety net (in case someone launches MainActivity manually)
        FirebaseUser currentUser = FirebaseAuth.getInstance().getCurrentUser();
        if (currentUser == null) {
            finish(); // Not logged in, end MainActivity
            return;
        }

        setContentView(R.layout.activity_main);
        bottomNav = findViewById(R.id.bottom_nav);

        // Setup fragments
        fragmentMap.put(R.id.nav_home, new HomeFragment());
        fragmentMap.put(R.id.nav_search, new SearchFragment());
        fragmentMap.put(R.id.nav_saved, new SavedFragment());
        fragmentMap.put(R.id.nav_profile, new ProfileFragment());

        // Set default fragment
        if (savedInstanceState == null) {
            loadFragment(fragmentMap.get(R.id.nav_home));
        }

        // Navigation listener
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment selected = fragmentMap.get(item.getItemId());
            if (selected != null) {
                loadFragment(selected);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }
}

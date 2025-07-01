package com.example.flavornest;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.flavornest.fragments.*;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;
    Map<Integer, Fragment> fragmentMap = new HashMap<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottom_nav);

        // Setup the mapping
        fragmentMap.put(R.id.nav_home, new HomeFragment());
        fragmentMap.put(R.id.nav_search, new SearchFragment());
        fragmentMap.put(R.id.nav_add, new AddFragment());
        fragmentMap.put(R.id.nav_saved, new SavedFragment());
        fragmentMap.put(R.id.nav_profile, new ProfileFragment());

        // Set default fragment
        if (savedInstanceState == null) {
            loadFragment(fragmentMap.get(R.id.nav_home));
        }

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

package com.josyam01.disney_marvelstudios;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.josyam01.disney_marvelstudios.databinding.ActivityMainBinding;
import com.josyam01.disney_marvelstudios.fragments.HomeFragment;
import com.josyam01.disney_marvelstudios.fragments.RequestComicFragment;
import com.josyam01.disney_marvelstudios.fragments.SettingsFragment;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    private HomeFragment homeFragment;
    private RequestComicFragment requestComicFragment;
    private SettingsFragment settingsFragment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        homeFragment = new HomeFragment();
        requestComicFragment = new RequestComicFragment();
        settingsFragment = new SettingsFragment();

        if (savedInstanceState == null) {
            loadFragment(homeFragment);
        }

        binding.bottomNavigation.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                loadFragment(homeFragment);
                return true;
            } else if (itemId == R.id.nav_request_comic) {
                loadFragment(requestComicFragment);
                return true;
            } else if (itemId == R.id.nav_settings) {
                loadFragment(settingsFragment);
                return true;
            }
            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        if (isFinishing()) return;
        
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .setReorderingAllowed(true)
                .commit();
    }
}
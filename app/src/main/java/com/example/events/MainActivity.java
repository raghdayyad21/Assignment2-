package com.example.events;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.events.databinding.ActivityMainBinding;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setSupportActionBar(binding.bar);
        getSupportFragmentManager().beginTransaction().add(R.id.container, HomeFragment.newInstance()).commit();
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, binding.navigationDrawer, binding.bar, R.string.open, R.string.close);
        binding.navigationDrawer.addDrawerListener(toggle);
        toggle.syncState();
        binding.navigationView.setNavigationItemSelectedListener(this);

        binding.bottomMenu.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.music) {
                getSupportFragmentManager().beginTransaction().replace(R.id.container, HomeFragment.newInstance()).commit();

            } else if (item.getItemId() == R.id.fav) {
                getSupportFragmentManager().beginTransaction().replace(R.id.container, SecondFragment.newInstance("Favourite")).commit();
            } else if (item.getItemId() == R.id.news) {
                getSupportFragmentManager().beginTransaction().replace(R.id.container, SecondFragment.newInstance("news")).commit();
            } else if (item.getItemId() == R.id.menu_profile) {
                getSupportFragmentManager().beginTransaction().replace(R.id.container, SecondFragment.newInstance("profile")).commit();
            }

            return true;
        });

        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (binding.bottomMenu.getSelectedItemId() != R.id.fav) {

                    binding.bottomMenu.setSelectedItemId(R.id.fav);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });

    }


    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {

        if (item.getItemId() == R.id.profile1) {
            binding.bottomMenu.setSelectedItemId(R.id.menu_profile);
        }
        binding.navigationDrawer.close();
        return true;
    }
}
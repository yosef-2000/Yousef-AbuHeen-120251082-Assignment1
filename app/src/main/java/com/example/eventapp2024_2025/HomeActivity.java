
package com.example.eventapp2024_2025;

import static android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.eventapp2024_2025.databinding.ActivityHomeBinding;

public class HomeActivity extends AppCompatActivity {

    SharedPreferences preferences;
    ActivityHomeBinding binding;
    MyViewModel viewModel;
    int userId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivityHomeBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        preferences = getSharedPreferences("Events_Preferences", MODE_PRIVATE);
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        userId = getIntent().getIntExtra("userId", -1);

        binding.addEventFab.setEnabled(false);

        viewModel.getUserByUserId(userId).observe(this, user -> {
            if (user != null) {
                binding.fullNameTv.setText(user.getFulName());
                binding.addEventFab.setEnabled(true);
            } else {
                binding.addEventFab.setEnabled(false);
                Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show();
            }
        });

        binding.eventsRv.setLayoutManager(new LinearLayoutManager(this));

        viewModel.getEventsByUserId(userId).observe(this, events -> {
            if (events != null) {
                EventAdapter adapter = new EventAdapter(events);
                binding.eventsRv.setAdapter(adapter);

                if (events.isEmpty()) {
                    binding.emptyEventsTv.setVisibility(View.VISIBLE);
                } else {
                    binding.emptyEventsTv.setVisibility(View.GONE);
                }
            }
        });

        binding.addEventFab.setOnClickListener(v -> {
            Intent intent = new Intent(HomeActivity.this, AddEventActivity.class);
            intent.putExtra("userId", userId);
            startActivity(intent);
        });

        binding.logoutBt.setOnClickListener(v -> {
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("remembered", false);
            editor.putInt("userId", -1);
            editor.apply();

            Intent intent = new Intent(HomeActivity.this, SignInActivity.class);
            intent.addFlags(FLAG_ACTIVITY_CLEAR_TOP);
            startActivity(intent);
            finish();
        });
    }
}

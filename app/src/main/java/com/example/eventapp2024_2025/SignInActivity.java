package com.example.eventapp2024_2025;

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

import com.example.eventapp2024_2025.databinding.ActivitySignInBinding;


public class SignInActivity extends AppCompatActivity {

    ActivitySignInBinding binding;
    boolean isPasswordVisible;
    MyViewModel viewModel;
    SharedPreferences sharedPreferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sharedPreferences = getSharedPreferences("Events_Preferences", MODE_PRIVATE);
        editor = sharedPreferences.edit();
        viewModel = new ViewModelProvider(this).get(MyViewModel.class);


        if (sharedPreferences.getBoolean("remembered", false)) {
            startActivity(new Intent(SignInActivity.this, HomeActivity.class)
                    .putExtra("userId", sharedPreferences.getInt("userId", -1)));
        }
        binding.signUpTv.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SignInActivity.this, SignUpActivity.class);
                startActivity(intent);

            }
        });
        binding.hidePasswordIv.setOnClickListener(v -> {
            isPasswordVisible = Utils.showHidePassword(isPasswordVisible, binding.passwordEt);
        });

        binding.signInBt.setOnClickListener(v -> {
            if (!binding.emailEt.getText().toString().isEmpty() && !binding.passwordEt.getText().toString().isEmpty()) {
                viewModel.getUserByEmailAndPassword(binding.emailEt.getText().toString(),
                        binding.passwordEt.getText().toString()).observe(SignInActivity.this, user -> {
                    if (user != null) {

                        if (binding.rememberMeSwitch.isChecked()) {
                            editor.putBoolean("remembered", true).apply();
                            editor.putInt("userId", user.getUserId()).apply();
                        }
                        Intent intent = new Intent(SignInActivity.this, HomeActivity.class);
                        intent.putExtra("userId", user.getUserId());
                        startActivity(intent);
                    } else {
                        Toast.makeText(SignInActivity.this, "Check Email Or Password", Toast.LENGTH_SHORT).show();

                    }
                });
            } else {
                Toast.makeText(SignInActivity.this, "Fill All Fields", Toast.LENGTH_SHORT).show();

            }
        });

    }
}
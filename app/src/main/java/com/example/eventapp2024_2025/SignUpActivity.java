package com.example.eventapp2024_2025;

import static android.content.Intent.FLAG_ACTIVITY_CLEAR_TOP;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;

import com.example.eventapp2024_2025.databinding.ActivitySignUpBinding;

public class SignUpActivity extends AppCompatActivity {

    ActivitySignUpBinding binding;
    boolean isPasswordVisible = false;
    boolean isConfirmPasswordVisible = false;
    MyViewModel viewModel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        EdgeToEdge.enable(this);
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        viewModel = new ViewModelProvider(this).get(MyViewModel.class);
        binding.SignInTv.setOnClickListener(v -> {
            startActivity(new Intent(SignUpActivity.this, SignInActivity.class).addFlags(FLAG_ACTIVITY_CLEAR_TOP));
        });
        binding.backIv.setOnClickListener(v -> {
            finish();
        });
        binding.hidePasswordIv.setOnClickListener(v -> {
            isPasswordVisible = Utils.showHidePassword(isPasswordVisible, binding.passwordEt);

        });
        binding.hideConfirmPasswordIv.setOnClickListener(v -> {
            isConfirmPasswordVisible = Utils.showHidePassword(isConfirmPasswordVisible, binding.confirmPasswordEt);
        });
        binding.signUpBt.setOnClickListener(v -> {
            if (!binding.fullNameEt.getText().toString().isEmpty()
                    && !binding.emailEt.getText().toString().isEmpty()
                    && !binding.passwordEt.getText().toString().isEmpty()
                    && !binding.confirmPasswordEt.getText().toString().isEmpty()


            ) {
                if (binding.passwordEt.getText().toString().equals(binding.confirmPasswordEt.getText().toString())) {
                    viewModel.getUserByEmail(binding.emailEt.getText().toString()).observe(SignUpActivity.this,user -> {
                        if (user ==null){
                            Bitmap userPhoto= BitmapFactory.decodeResource(getResources(),R.drawable.person_icon);
                            viewModel.insertUser(new User(binding.fullNameEt.getText().toString(),
                                    binding.emailEt.getText().toString(),
                                    binding.passwordEt.getText().toString(),
                                    userPhoto
                                    ));
                            finish();
                        }else {
                            Toast.makeText(SignUpActivity.this, "Email already Exist", Toast.LENGTH_SHORT).show();

                        }
                    });
                } else {
                    Toast.makeText(SignUpActivity.this, "Password and confirm password don't", Toast.LENGTH_SHORT).show();

                }
            } else {
                Toast.makeText(SignUpActivity.this, "Fill All Fields", Toast.LENGTH_SHORT).show();
            }

        });

    }
}
package com.app.waste_collection.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.app.waste_collection.MainActivity;
import com.app.waste_collection.R;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnLoginSubmit = findViewById(R.id.btnLoginSubmit);
        TextView tvGoToRegister = findViewById(R.id.tvGoToRegister);

        // Go to Register Screen
        tvGoToRegister.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });

        // Submit Login
        btnLoginSubmit.setOnClickListener(v -> {
            // Later: Add validation and database check here

            // For now, go straight to MainActivity
            Intent intent = new Intent(LoginActivity.this, MainActivity.class);
            startActivity(intent);
            finish(); // Prevents going back to login screen with the back button
        });
    }
}
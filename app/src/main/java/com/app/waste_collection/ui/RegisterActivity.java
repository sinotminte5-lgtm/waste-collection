package com.app.waste_collection.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.app.waste_collection.R;

public class RegisterActivity extends AppCompatActivity {

    // Declare UI components
    private EditText etName, etEmail, etPhone, etPassword;
    private Spinner spinnerCategory;
    private Button btnRegisterSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // 1. Initialize Views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etPassword = findViewById(R.id.etPassword);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnRegisterSubmit = findViewById(R.id.btnRegisterSubmit);
        TextView tvGoToLogin = findViewById(R.id.tvGoToLogin);

        // 2. Setup the Spinner (Dropdown)
        // Create an array of your categories
        String[] categories = {"Household", "Hotel", "Small Business"};

        // Create an adapter to format the array data for the Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        // Attach the adapter to the spinner
        spinnerCategory.setAdapter(adapter);

        // 3. Setup Click Listeners

        // Go back to Login Screen
        tvGoToLogin.setOnClickListener(v -> {
            finish();
        });

        // Submit Registration
        btnRegisterSubmit.setOnClickListener(v -> {
            // Get the text from the input fields
            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Get the selected item from the Spinner
            String selectedCategory = spinnerCategory.getSelectedItem().toString();

            // Basic Validation
            if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                // Success!
                // Later, you will send 'name', 'email', 'phone', 'password', and 'selectedCategory' to your database.

                Toast.makeText(this, "Registered as: " + selectedCategory, Toast.LENGTH_LONG).show();

                // Go back to Login screen
                finish();
            }
        });
    }
}
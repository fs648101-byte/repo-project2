package com.example.smartconnect;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.activity.OnBackPressedCallback;

public class LoginActivity extends AppCompatActivity {

    // Declare UI components
    private Button btnBack, btnLogin;
    private EditText etEmail, etPassword;
    private TextView tvForgotPassword, tvSignupRedirect;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        // Hide the action bar if exists
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize UI components
        initViews();

        // Set up click listeners
        setupClickListeners();

        // Handle back button (new way)
        setupBackPressedHandler();
    }

    private void initViews() {
        btnBack = findViewById(R.id.btnBack);
        btnLogin = findViewById(R.id.btnLogin);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        tvSignupRedirect = findViewById(R.id.tvSignupRedirect);
    }

    private void setupClickListeners() {
        // Back button - go to previous activity
        btnBack.setOnClickListener(v -> {
            onBackPressed(); // Go back to previous activity
        });

        // Login button
        btnLogin.setOnClickListener(v -> {
            performLogin();
        });

        // Forgot password
        tvForgotPassword.setOnClickListener(v -> {
            showForgotPasswordDialog();
        });

        // Sign up redirect
        tvSignupRedirect.setOnClickListener(v -> {
            goToSignupActivity();
        });
    }

    private void setupBackPressedHandler() {
        // New way to handle back button (for newer Android versions)
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                // Handle back button press
                finish();
            }
        });
    }

    private void performLogin() {
        // Get input values
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validation
        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return;
        }

        if (password.isEmpty()) {
            etPassword.setError("Password is required");
            etPassword.requestFocus();
            return;
        }

        // Basic email validation
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            etEmail.requestFocus();
            return;
        }

        // Password length validation
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            etPassword.requestFocus();
            return;
        }

        // Show loading/processing message
        Toast.makeText(this, "Logging in...", Toast.LENGTH_SHORT).show();

        // DEMO LOGIN - Always works for testing
        // Remove this in production and add your actual login logic

        // Option 1: Accept any email with password "123456"
        if (password.equals("123456")) {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // Option 2: Check SharedPreferences for saved user
        SharedPreferences sharedPreferences = getSharedPreferences("UserData", MODE_PRIVATE);
        String savedEmail = sharedPreferences.getString("email", "");
        String savedPassword = sharedPreferences.getString("password", "");

        if (email.equals(savedEmail) && password.equals(savedPassword)) {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // Option 3: Hardcoded demo users
        if (isValidDemoUser(email, password)) {
            Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
            finish();
            return;
        }

        // If nothing matches
        Toast.makeText(this, "Invalid credentials. Try: Email: test@test.com, Password: 123456", Toast.LENGTH_LONG).show();
    }

    private boolean isValidDemoUser(String email, String password) {
        // Demo users for testing
        String[][] demoUsers = {
                {"ali123@gmail.com", "password123"},
                {"test@test.com", "123456"},
                {"user@gmail.com", "user123"},
                {"admin@admin.com", "admin123"}
        };

        for (String[] user : demoUsers) {
            if (user[0].equals(email) && user[1].equals(password)) {
                return true;
            }
        }
        return false;
    }

    private void showForgotPasswordDialog() {
        Toast.makeText(this, "Forgot Password clicked", Toast.LENGTH_SHORT).show();
        // Navigate to ForgotPasswordActivity
        Intent intent = new Intent(LoginActivity.this, ForgotPasswordActivity.class);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }

    private void goToSignupActivity() {
        Intent intent = new Intent(LoginActivity.this, SignupActivity.class);
        startActivity(intent);
        // Optional: Add transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }


}
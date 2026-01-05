package com.example.smartconnect;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Find views
        Button btnBack = findViewById(R.id.btnBackForgot);
        Button btnSendResetLink = findViewById(R.id.btnSendResetLink);
        EditText etEmail = findViewById(R.id.etForgotEmail);
        TextView tvSuccessMessage = findViewById(R.id.tvSuccessMessage);

        // Back button - Go back to LoginActivity
        btnBack.setOnClickListener(v -> {
            Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        // Send Reset Link button
        btnSendResetLink.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();

            if (email.isEmpty()) {
                etEmail.setError("Email is required");
                return;
            }

            // Basic email validation
            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                etEmail.setError("Enter a valid email");
                return;
            }

            // Show sending message
            Toast.makeText(this, "Sending reset link to " + email, Toast.LENGTH_SHORT).show();

            // Show success message
            tvSuccessMessage.setVisibility(TextView.VISIBLE);

            // Clear email field
            etEmail.setText("");

            // Show success toast
            Toast.makeText(this, "Password reset link sent!", Toast.LENGTH_LONG).show();

            // Auto go back to login after 3 seconds
            new android.os.Handler().postDelayed(() -> {
                Intent intent = new Intent(ForgotPasswordActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            }, 3000);
        });
    }


}
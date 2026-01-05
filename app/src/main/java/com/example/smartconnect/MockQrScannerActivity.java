package com.example.smartconnect;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;

public class MockQrScannerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mock_qr_scanner);

        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Initialize views
        Button btnBack = findViewById(R.id.btnBackScanner);
        Button btnScanMock = findViewById(R.id.btnScanMock);
        TextView tvResult = findViewById(R.id.tvResult);
        EditText etMockQrCode = findViewById(R.id.etMockQrCode);

        // Set default mock QR code
        etMockQrCode.setText("https://smartconnect.example.com/user123");

        // Back button
        btnBack.setOnClickListener(v -> {
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        });

        // Mock Scan button
        btnScanMock.setOnClickListener(v -> {
            performMockScan(etMockQrCode, tvResult);
        });

        // Auto scan after 2 seconds (for demo)
        new Handler().postDelayed(() -> {
            performMockScan(etMockQrCode, tvResult);
        }, 2000);

        // Handle back button (new way)
        setupBackPressedHandler();
    }

    private void performMockScan(EditText etMockQrCode, TextView tvResult) {
        // Make variables effectively final for lambda
        final EditText qrInput = etMockQrCode;
        final TextView resultView = tvResult;

        String mockResult = qrInput.getText().toString().trim();

        if (mockResult.isEmpty()) {
            mockResult = "QR Code: " + System.currentTimeMillis();
        }

        // Show scanning animation
        resultView.setText("Scanning...");
        Toast.makeText(this, "Scanning QR Code...", Toast.LENGTH_SHORT).show();

        // Simulate scan delay
        final String finalResult = mockResult;
        new Handler().postDelayed(() -> {
            resultView.setText("Scanned: " + finalResult);
            Toast.makeText(this, "QR Code Scanned Successfully!", Toast.LENGTH_LONG).show();

            // Return result
            Intent returnIntent = new Intent();
            returnIntent.putExtra("SCAN_RESULT", finalResult);
            setResult(RESULT_OK, returnIntent);

            // Auto close
            new Handler().postDelayed(this::finish, 2000);
        }, 1500);
    }

    private void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                finish();
                overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            }
        });
    }
}
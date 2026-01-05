package com.example.smartconnect;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class QrScannerActivity extends AppCompatActivity {

    private TextView tvScanResult;
    private Button btnBack;
    private static final int CAMERA_PERMISSION_CODE = 100;

    // Activity Result Launcher
    private final ActivityResultLauncher<Intent> qrScannerLauncher = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String scannedData = result.getData().getStringExtra("SCAN_RESULT");
                    if (scannedData != null) {
                        handleScannedResult(scannedData);
                    }
                } else {
                    tvScanResult.setText("Scan cancelled");
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_simple_qr_scanner);

        // Hide action bar
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        initializeViews();
        checkCameraPermission();
    }

    private void initializeViews() {
        tvScanResult = findViewById(R.id.tvScanResult);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> finishWithTransition());

        // Camera preview area click
        View cameraContainer = findViewById(R.id.cameraContainer);
        if (cameraContainer != null) {
            cameraContainer.setOnClickListener(v -> startQrScan());
        }

        // Manual scan button
        Button btnScan = findViewById(R.id.btnScan);
        if (btnScan != null) {
            btnScan.setOnClickListener(v -> startQrScan());
        }
    }

    private void checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            tvScanResult.setText("Tap to scan QR code");
        } else {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_CODE);
        }
    }

    private void startQrScan() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            checkCameraPermission();
            return;
        }

        // Check if ZXing app is available
        try {
            Intent intent = new Intent("com.google.zxing.client.android.SCAN");
            intent.putExtra("SCAN_MODE", "QR_CODE_MODE");
            qrScannerLauncher.launch(intent);
        } catch (Exception e) {
            // ZXing app not installed
            showInstallDialog();
        }
    }

    private void showInstallDialog() {
        new AlertDialog.Builder(this)
                .setTitle("QR Scanner Required")
                .setMessage("Install QR Scanner app to scan codes?")
                .setPositiveButton("Install", (dialog, which) -> {
                    openPlayStore();
                })
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void openPlayStore() {
        try {
            Intent playStoreIntent = new Intent(Intent.ACTION_VIEW);
            playStoreIntent.setData(android.net.Uri.parse(
                    "market://details?id=com.google.zxing.client.android"));
            startActivity(playStoreIntent);
        } catch (Exception e) {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW);
            browserIntent.setData(android.net.Uri.parse(
                    "https://play.google.com/store/apps/details?id=com.google.zxing.client.android"));
            startActivity(browserIntent);
        }
    }

    private void handleScannedResult(String scannedData) {
        tvScanResult.setText("Scanned: " + scannedData);
        Toast.makeText(this, "QR Code Scanned!", Toast.LENGTH_SHORT).show();

        // Return result to calling activity
        Intent returnIntent = new Intent();
        returnIntent.putExtra("QR_RESULT", scannedData);
        setResult(RESULT_OK, returnIntent);

        // Auto close after 2 seconds
        new android.os.Handler().postDelayed(this::finishWithTransition, 2000);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == CAMERA_PERMISSION_CODE) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                tvScanResult.setText("Tap to scan QR code");
            } else {
                Toast.makeText(this, "Camera permission required", Toast.LENGTH_SHORT).show();
                finishWithTransition();
            }
        }
    }

    private void finishWithTransition() {
        finish();
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
    }
}
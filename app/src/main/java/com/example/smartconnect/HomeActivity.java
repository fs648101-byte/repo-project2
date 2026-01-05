package com.example.smartconnect;  // یہی package name use کریں

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.journeyapps.barcodescanner.BarcodeEncoder;
import com.journeyapps.barcodescanner.ScanContract;
import com.journeyapps.barcodescanner.ScanOptions;

public class HomeActivity extends AppCompatActivity {

    // UI Elements
    private ImageView imgQR;
    private Button btnScan;
    private Button btnLogout;

    // QR Scanner Launcher
    private ActivityResultLauncher<ScanOptions> qrLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // Initialize views
        imgQR = findViewById(R.id.imgQR);
        btnScan = findViewById(R.id.btnScan);
        btnLogout = findViewById(R.id.btnLogout);

        // Initialize QR Scanner
        initializeQRScanner();

        // Generate QR Code
        generateQR("Welcome to SmartConnect");

        // Setup button click listeners
        setupButtonListeners();
    }

    private void initializeQRScanner() {
        qrLauncher = registerForActivityResult(
                new ScanContract(),
                result -> {
                    if (result.getContents() != null) {
                        // Successfully scanned
                        String scannedData = result.getContents();
                        Toast.makeText(
                                HomeActivity.this,
                                "Scanned: " + scannedData,
                                Toast.LENGTH_LONG
                        ).show();

                        // Process the scanned data
                        processScannedData(scannedData);
                    } else {
                        // Scan cancelled
                        Toast.makeText(
                                HomeActivity.this,
                                "Scan cancelled",
                                Toast.LENGTH_SHORT
                        ).show();
                    }
                }
        );
    }

    private void setupButtonListeners() {
        // Scan Button
        btnScan.setOnClickListener(view -> {
            startQRScan();
        });

        // Logout Button
        if (btnLogout != null) {
            btnLogout.setOnClickListener(view -> {
                // Navigate back to Login
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                finish();
            });
        }
    }

    private void generateQR(String content) {
        try {
            MultiFormatWriter writer = new MultiFormatWriter();
            BitMatrix matrix = writer.encode(
                    content,
                    BarcodeFormat.QR_CODE,
                    500,
                    500
            );

            BarcodeEncoder encoder = new BarcodeEncoder();
            Bitmap bitmap = encoder.createBitmap(matrix);

            imgQR.setImageBitmap(bitmap);

        } catch (WriterException e) {
            e.printStackTrace();
            Toast.makeText(
                    this,
                    "Failed to generate QR code",
                    Toast.LENGTH_SHORT
            ).show();
        } catch (Exception e) {
            e.printStackTrace();
            Toast.makeText(
                    this,
                    "Error: " + e.getMessage(),
                    Toast.LENGTH_SHORT
            ).show();
        }
    }

    private void startQRScan() {
        ScanOptions options = new ScanOptions();
        options.setPrompt("Scan a QR Code");
        options.setBeepEnabled(false);
        options.setOrientationLocked(false);
        options.setDesiredBarcodeFormats(ScanOptions.QR_CODE);

        // Use default scanner activity
        qrLauncher.launch(options);
    }

    private void processScannedData(String data) {
        // Process the scanned QR code data
        Toast.makeText(
                this,
                "Processing scanned data: " + data,
                Toast.LENGTH_SHORT
        ).show();

        // You can add your processing logic here
        // For example: open URL, save to database, etc.
    }
}
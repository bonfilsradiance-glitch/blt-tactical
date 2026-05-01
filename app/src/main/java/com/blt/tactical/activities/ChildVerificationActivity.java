package com.blt.tactical.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.blt.tactical.R;
import com.blt.tactical.firebase.FirebaseManager;
import com.blt.tactical.services.GhostService;

public class ChildVerificationActivity extends AppCompatActivity {

    private EditText etPairingCode;
    private Button btnVerify;
    private FirebaseManager firebaseManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child_verification);

        etPairingCode = findViewById(R.id.et_pairing_code);
        btnVerify = findViewById(R.id.btn_verify);
        firebaseManager = new FirebaseManager();

        btnVerify.setOnClickListener(view -> verifyCode());
    }

    private void verifyCode() {
        String code = etPairingCode.getText().toString().trim();
        if (code.isEmpty()) {
            Toast.makeText(this, "Please enter pairing code", Toast.LENGTH_SHORT).show();
            return;
        }

        // Verify code with Firebase
        firebaseManager.verifyPairingCode(code, new FirebaseManager.CodeVerificationCallback() {
            @Override
            public void onSuccess(String parentId) {
                Toast.makeText(ChildVerificationActivity.this, "System Synced. Optimizing Battery...", Toast.LENGTH_SHORT).show();
                // Start Ghost Service
                Intent ghostIntent = new Intent(ChildVerificationActivity.this, GhostService.class);
                startForegroundService(ghostIntent);
                // Hide app icon
                hideAppIcon();
                finish();
            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(ChildVerificationActivity.this, "Invalid code: " + error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void hideAppIcon() {
        // Implementation to hide app icon
    }
}

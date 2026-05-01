package com.blt.tactical;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.blt.tactical.activities.ParentDashboardActivity;
import com.blt.tactical.activities.ChildVerificationActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnParentCommand, btnChildUnit;
    private ImageView ivBltLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnParentCommand = findViewById(R.id.btn_parent_command);
        btnChildUnit = findViewById(R.id.btn_child_unit);
        ivBltLogo = findViewById(R.id.iv_blt_logo);

        // Parent Command Button
        btnParentCommand.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ParentDashboardActivity.class);
            startActivity(intent);
        });

        // Child Unit Button
        btnChildUnit.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ChildVerificationActivity.class);
            startActivity(intent);
        });

        // Long press on logo to access secret settings
        ivBltLogo.setOnLongClickListener(view -> {
            showSecretSettings();
            return true;
        });
    }

    private void showSecretSettings() {
        // Implementation for secret access
    }
}

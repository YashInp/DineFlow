package com.example.dineflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        Button btnManager = findViewById(R.id.btnManager);
        Button btnChef = findViewById(R.id.btnChef);
        Button btnWaiter = findViewById(R.id.btnWaiter);

        btnManager.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this,
                    ManagerActivity.class));
        });

        btnChef.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this,
                    ChefActivity.class));
        });

        btnWaiter.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this,
                    WaiterActivity.class));
        });
    }
}
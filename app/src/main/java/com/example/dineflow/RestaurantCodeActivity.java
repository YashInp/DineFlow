package com.example.dineflow;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RestaurantCodeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_restaurant_code);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        EditText etRestaurantCode = findViewById(R.id.etRestaurantCode);
        Button btnContinue = findViewById(R.id.btnContinue);

        btnContinue.setOnClickListener(v -> {

            String code = etRestaurantCode.getText().toString().trim().toUpperCase();

            if (code.equals("REST123")) {
                Intent intent =new Intent(RestaurantCodeActivity.this, MainActivity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(RestaurantCodeActivity.this, "Invalid Restaurant Code",Toast.LENGTH_SHORT).show();
            }
        });
    }
}
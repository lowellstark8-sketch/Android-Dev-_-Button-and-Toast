package com.example.assignment1_jalmasco;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnInvi, btnPink;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Link buttons from XML
        btnInvi = findViewById(R.id.btnInvi);
        btnPink = findViewById(R.id.btnPink);

        // First button
        btnInvi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                btnInvi.setVisibility(View.INVISIBLE);
            }
        });

        // Second button
        btnPink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(
                        MainActivity.this,
                        "to do, to do, to do, to do...",
                        Toast.LENGTH_SHORT
                ).show();

                btnInvi.setVisibility(View.VISIBLE);
            }
        });

        // Window insets
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}

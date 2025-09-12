package com.example.activity_widget;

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

        Button v1 = findViewById(R.id.btnVista1);
        Button v2 = findViewById(R.id.btnVista2);

        v1.setOnClickListener(v ->startActivity(new Intent(this, Vista1Activity.class)));
        v2.setOnClickListener(v ->startActivity(new Intent(this, Vista2Activity.class)));
    }
}
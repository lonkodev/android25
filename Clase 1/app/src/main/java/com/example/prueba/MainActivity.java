package com.example.prueba;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private Button btn_prueba;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn_prueba =findViewById(R.id.btn_prueba);

        Toast.makeText(this, "Hola Mundo", Toast.LENGTH_SHORT).show();

        btn_prueba.setOnClickListener(v -> Toast.makeText(this, "Hola", Toast.LENGTH_SHORT).show());




    }
}
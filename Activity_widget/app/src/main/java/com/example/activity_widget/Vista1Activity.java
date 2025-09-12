package com.example.activity_widget;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.w3c.dom.Text;

public class Vista1Activity  extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vista1_root);

        EditText et = findViewById(R.id.etEntrada);
        Button btn = findViewById(R.id.btnProcesar);
        TextView tv = findViewById(R.id.tvResultado);

        btn.setOnClickListener(v -> {
            String texto = et.getText().toString().trim();
            tv.setText(texto.isEmpty() ? "Resultado : -": "Resultado : " + texto.toUpperCase());

        });



    }
}

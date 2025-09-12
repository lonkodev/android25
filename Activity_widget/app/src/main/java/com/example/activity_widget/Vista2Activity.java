package com.example.activity_widget;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TableLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class Vista2Activity  extends AppCompatActivity {
    private TableLayout table;
    private int nextId = 3;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.vista2_root);

        table = findViewById(R.id.tableLayout);
        Button btnAdd= findViewById(R.id.btnAgregarFila);

        btnAdd.setOnClickListener( v -> agregarFila() );
    }
    private void agregarFila() {
        TextView tv1 = crearCeldas("Celda5 " + nextId);
        TextView tv2 = crearCeldas("Celda6 " + (nextId+1));
        TextView tv3 = crearCeldas("Celda7 " + (nextId+2));

        TableLayout.LayoutParams params = new TableLayout.LayoutParams(
            TableLayout.LayoutParams.MATCH_PARENT,
            TableLayout.LayoutParams.WRAP_CONTENT
        );

        android.widget.TableRow row = new android.widget.TableRow(this);
        row.setLayoutParams(params);
        row.addView(tv1);
        row.addView(tv2);
        row.addView(tv3);

        table.addView(row);
    }
    private TextView crearCeldas( String texto ) {
        TextView tv = new TextView(this);
        tv.setId(nextId++);
        tv.setText(texto);
        tv.setPadding(5,5,5,5);
        return tv;
    }


}

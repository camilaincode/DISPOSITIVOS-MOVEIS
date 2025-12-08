package com.example.tabuada;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class Tabuada extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tabuada);
        TextView tv = findViewById(R.id.tabuada);
        Intent i = getIntent();
        double numero = i.getDoubleExtra("NUMERO",0);

        String resultado = "";
        for (int y = 1; y <= 10; y++) {
            resultado += numero + "x" + y + "=" + (numero * y) + "\n";
        }

        tv.setText(resultado);
    }
}

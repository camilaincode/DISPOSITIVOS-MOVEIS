package com.example.imc;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText tfPeso;
    private EditText tfAltura;
    private Button btnCalcular;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tfPeso = findViewById(R.id.tfPeso);
        tfAltura = findViewById(R.id.tfAltura);
        btnCalcular = findViewById(R.id.btnCalcular);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateIMC();
            }
        });
    }

    private void calculateIMC() {
        String Peso = tfPeso.getText().toString();
        String Altura = tfAltura.getText().toString();

        if (!Peso.isEmpty() && !Altura.isEmpty()) {
            double weight = Double.parseDouble(Peso);
            double height = Double.parseDouble(Altura);
            double imc = weight / (height * height);

            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
            intent.putExtra("IMC_VALUE", imc);
            startActivity(intent);
        }
    }
}
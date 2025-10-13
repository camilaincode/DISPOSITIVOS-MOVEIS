package com.example.imc;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    private TextView tvResultado;
    private TextView tvClassificacao;
    private Button btnVoltar;

    private ImageView imgv;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);

        tvResultado = findViewById(R.id.tvResultado);
        tvClassificacao = findViewById(R.id.tvClaissifcacao);
        btnVoltar = findViewById(R.id.btnVoltar);
        imgv = findViewById(R.id.imageView2);

        double imc = getIntent().getDoubleExtra("IMC_VALUE", 0);
        tvResultado.setText(String.format("IMC: %.2f", imc));
        tvClassificacao.setText(getClassification(imc));

        if (imc < 18.5) {
            imgv.setImageResource(R.drawable.abaixopeso);
        } else if (imc < 24.9) {
            imgv.setImageResource(R.drawable.normal);
        } else if (imc < 29.9) {
            imgv.setImageResource(R.drawable.sobrepeso);
        } else if (imc < 34.9) {
            imgv.setImageResource(R.drawable.obesidade1);
        } else if (imc < 39.9) {
            imgv.setImageResource(R.drawable.obesidade2);
        } else {
            imgv.setImageResource(R.drawable.obesidade3);
        }

        btnVoltar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private String getClassification(double imc) {
        if (imc < 18.5) {
            imgv.setImageResource(R.drawable.abaixopeso);
            return "Classificação: Abaixo do peso";
        } else if (imc < 24.9) {
            imgv.setImageResource(R.drawable.normal);
            return "Classificação: Peso normal";
        } else if (imc < 29.9) {
            imgv.setImageResource(R.drawable.sobrepeso);
            return "Classificação: Sobrepeso";
        } else if (imc < 34.9) {
            imgv.setImageResource(R.drawable.obesidade1);
            return "Classificação: Obesidade grau 1";
        } else if (imc < 39.9) {
            imgv.setImageResource(R.drawable.obesidade2);
            return "Classificação: Obesidade grau 2";
        } else {
            imgv.setImageResource(R.drawable.obesidade3);
            return "Classificação: Obesidade grau 3";
        }
    }
}

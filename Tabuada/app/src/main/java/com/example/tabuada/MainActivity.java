package com.example.tabuada;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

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
        EditText tf = findViewById(R.id.tfNumber);
        Button btn = findViewById(R.id.button);

        btn.setOnClickListener(e -> {
            String texto = tf.getText().toString();

            if (texto.isEmpty()) {
                tf.setError("DIGITE ALGUM NUMERO.");
                return;
        }
            double numero = Double.parseDouble(texto);

            Intent intent = new Intent(MainActivity.this, Tabuada.class);
            intent.putExtra("NUMERO", numero);
            startActivity(intent);
        });


        }
}
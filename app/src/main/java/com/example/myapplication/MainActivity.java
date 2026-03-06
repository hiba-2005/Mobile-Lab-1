package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // variable qui stocke le nombre
    private int number = 0;

    // référence du TextView
    private TextView txtNumber;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // connexion avec les éléments du layout XML
        txtNumber = findViewById(R.id.txtNumber);
        Button btnMessage = findViewById(R.id.btnMessage);
        Button btnAdd = findViewById(R.id.btnAdd);

        // bouton pour afficher un message
        btnMessage.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Bienvenue dans l'application !", Toast.LENGTH_SHORT).show()
        );

        // bouton pour augmenter le compteur
        btnAdd.setOnClickListener(v -> {
            number++;
            txtNumber.setText(String.valueOf(number));
        });
    }
}
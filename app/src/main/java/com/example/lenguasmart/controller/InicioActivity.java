package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;

public class InicioActivity extends AppCompatActivity {

    private Button btnRegistroInicio;
    private Button btnSeleccionIdioma;
    private Button btnUnidades;
    private Button btnProgreso;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        btnRegistroInicio = findViewById(R.id.btnRegistroInicio);
        btnSeleccionIdioma = findViewById(R.id.btnSeleccionIdioma);
        btnUnidades = findViewById(R.id.btnUnidades);
        btnProgreso = findViewById(R.id.btnProgreso);

        btnRegistroInicio.setOnClickListener(v -> {
            startActivity(new Intent(
                    InicioActivity.this,
                    RegistroActivity.class
            ));
        });

        btnSeleccionIdioma.setOnClickListener(v -> {
            startActivity(new Intent(
                    InicioActivity.this,
                    SeleccionIdiomaActivity.class
            ));
        });

        btnUnidades.setOnClickListener(v -> {
            startActivity(new Intent(
                    InicioActivity.this,
                    ListaUnidadesActivity.class
            ));
        });

        btnProgreso.setOnClickListener(v -> {
            startActivity(new Intent(
                    InicioActivity.this,
                    ProgresoActivity.class
            ));
        });
    }
}

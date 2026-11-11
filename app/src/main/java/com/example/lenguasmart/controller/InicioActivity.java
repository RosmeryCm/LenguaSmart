package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;

public class InicioActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        Button btnRegistro = findViewById(R.id.btnRegistroInicio);
        Button btnIdioma = findViewById(R.id.btnSeleccionIdioma);
        Button btnUnidades = findViewById(R.id.btnUnidades);
        Button btnProgreso = findViewById(R.id.btnProgreso);

        btnRegistro.setOnClickListener(v ->
                startActivity(new Intent(this, RegistroActivity.class)));

        btnIdioma.setOnClickListener(v ->
                startActivity(new Intent(this, SeleccionIdiomaActivity.class)));

        btnUnidades.setOnClickListener(v ->
                startActivity(new Intent(this, ListaUnidadesActivity.class)));

        btnProgreso.setOnClickListener(v ->
                startActivity(new Intent(this, ProgresoActivity.class)));
    }
}



package com.example.lenguasmart.controller;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;

public class ProgresoActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);

        EditText etUnidad = findViewById(R.id.etUnidad);
        RadioGroup rgDificultad = findViewById(R.id.rgDificultad);
        CheckBox checkRepetir = findViewById(R.id.checkRepetir);
        Button btnGuardar = findViewById(R.id.btnGuardarProgreso);

        btnGuardar.setOnClickListener(v -> {

            if (etUnidad.getText().toString().trim().isEmpty()) {
                etUnidad.setError("Escribe la unidad practicada");
                return;
            }

            if (rgDificultad.getCheckedRadioButtonId() == -1) {
                Toast.makeText(this,
                        "Selecciona una dificultad",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Progreso registrado correctamente",
                    Toast.LENGTH_SHORT).show();
        });
    }
}


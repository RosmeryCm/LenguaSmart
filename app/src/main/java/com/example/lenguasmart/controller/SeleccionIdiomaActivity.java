package com.example.aprendeidiomas.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example..aprendeidiomas.R;

public class SeleccionIdiomaActivity extends AppCompatActivity {

    Spinner spIdioma;
    RadioGroup rgNivel;
    Button btnContinuar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seleccion_idioma);

        spIdioma = findViewById(R.id.spIdioma);
        rgNivel = findViewById(R.id.rgNivel);
        btnContinuar = findViewById(R.id.btnContinuar);

        String[] idiomas = {"Selecciona un idioma", "Inglés", "Francés", "Portugués", "Italiano"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                idiomas
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spIdioma.setAdapter(adapter);

        btnContinuar.setOnClickListener(v -> {

            if (spIdioma.getSelectedItemPosition() == 0) {
                Toast.makeText(this,
                        "Selecciona un idioma",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            int seleccionado = rgNivel.getCheckedRadioButtonId();

            if (seleccionado == -1) {
                Toast.makeText(this,
                        "Selecciona tu nivel",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            String idioma = spIdioma.getSelectedItem().toString();

            Toast.makeText(this,
                    "Idioma seleccionado: " + idioma,
                    Toast.LENGTH_SHORT).show();
        });
    }
}

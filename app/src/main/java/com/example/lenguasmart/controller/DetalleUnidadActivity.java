package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.google.android.material.button.MaterialButton;

public class DetalleUnidadActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_detalle_unidad);

        TextView tvTitulo = findViewById(R.id.tvDetalleTitulo);
        TextView tvIdioma = findViewById(R.id.tvDetalleIdioma);
        TextView tvDescripcion = findViewById(R.id.tvDetalleDescripcion);
        TextView tvNivel = findViewById(R.id.tvDetalleNivel);
        TextView tvCantidad = findViewById(R.id.tvDetalleCantidad);

        MaterialButton btnPracticar =
                findViewById(R.id.btnPracticarUnidad);

        MaterialButton btnVolver =
                findViewById(R.id.btnVolverDetalle);

        final String titulo = obtenerTexto(
                getIntent().getStringExtra("titulo"),
                "Unidad de aprendizaje"
        );

        final String idioma = obtenerTexto(
                getIntent().getStringExtra("idioma"),
                "No especificado"
        );

        final String descripcion = obtenerTexto(
                getIntent().getStringExtra("descripcion"),
                "Sin descripción"
        );

        final String nivel = obtenerTexto(
                getIntent().getStringExtra("nivel"),
                "No especificado"
        );

        int cantidad = getIntent().getIntExtra("cantidad", 0);

        tvTitulo.setText(titulo);
        tvIdioma.setText("Idioma: " + idioma);
        tvDescripcion.setText(descripcion);
        tvNivel.setText("Nivel: " + nivel);
        tvCantidad.setText(cantidad + " palabras");

        btnVolver.setOnClickListener(v -> finish());

        btnPracticar.setText("Comenzar evaluación");

        btnPracticar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DetalleUnidadActivity.this,
                    PracticaActivity.class
            );

            intent.putExtra("titulo", titulo);
            intent.putExtra("idioma", idioma);
            intent.putExtra("nivel", nivel);

            startActivity(intent);
        });
    }

    private String obtenerTexto(String valor, String valorPredeterminado) {
        if (valor == null || valor.trim().isEmpty()) {
            return valorPredeterminado;
        }

        return valor;
    }
}

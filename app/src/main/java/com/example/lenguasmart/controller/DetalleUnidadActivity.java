package com.example.lenguasmart.controller;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;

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

        tvTitulo.setText(getIntent().getStringExtra("titulo"));
        tvIdioma.setText(getIntent().getStringExtra("idioma"));
        tvDescripcion.setText(getIntent().getStringExtra("descripcion"));
        tvNivel.setText(getIntent().getStringExtra("nivel"));

        tvCantidad.setText(
                "Cantidad de palabras: " +
                        getIntent().getIntExtra("cantidad", 0)
        );
    }
}


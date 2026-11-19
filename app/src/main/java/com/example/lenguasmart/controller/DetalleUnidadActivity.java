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

        String titulo = getIntent().getStringExtra("titulo");
        String idioma = getIntent().getStringExtra("idioma");
        String descripcion = getIntent().getStringExtra("descripcion");
        String nivel = getIntent().getStringExtra("nivel");

        int cantidad = getIntent().getIntExtra("cantidad", 0);

        tvTitulo.setText(titulo != null ? titulo : "Unidad");
        tvIdioma.setText(idioma != null ? idioma : "No especificado");
        tvDescripcion.setText(
                descripcion != null ? descripcion : "Sin descripción"
        );
        tvNivel.setText(nivel != null ? nivel : "No especificado");
        tvCantidad.setText("Cantidad de palabras: " + cantidad);
    }
}

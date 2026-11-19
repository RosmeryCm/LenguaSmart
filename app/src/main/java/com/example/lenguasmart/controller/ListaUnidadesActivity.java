package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.model.DatosEjemplo;
import com.example.lenguasmart.model.Unidad;
import com.example.lenguasmart.view.UnidadAdapter;

import java.util.List;

public class ListaUnidadesActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lista_unidades);

        RecyclerView rvUnidades = findViewById(R.id.rvUnidades);

        rvUnidades.setLayoutManager(
                new LinearLayoutManager(this)
        );

        List<Unidad> unidades =
                DatosEjemplo.obtenerUnidades();

        if (unidades == null || unidades.isEmpty()) {
            Toast.makeText(
                    this,
                    "No hay unidades disponibles",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        UnidadAdapter adapter = new UnidadAdapter(
                unidades,
                unidad -> {

                    Intent intent = new Intent(
                            ListaUnidadesActivity.this,
                            DetalleUnidadActivity.class
                    );

                    intent.putExtra("titulo", unidad.getTitulo());
                    intent.putExtra("idioma", unidad.getIdioma());
                    intent.putExtra("descripcion", unidad.getDescripcion());
                    intent.putExtra("nivel", unidad.getNivel());
                    intent.putExtra(
                            "cantidad",
                            unidad.getCantidadPalabras()
                    );

                    startActivity(intent);
                }
        );

        rvUnidades.setAdapter(adapter);
    }
}

package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.model.DatosEjemplo;
import com.example.lenguasmart.model.PreferenciasAprendizaje;
import com.example.lenguasmart.model.Unidad;
import com.example.lenguasmart.view.UnidadAdapter;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ListaUnidadesActivity extends AppCompatActivity {

    private RecyclerView rvUnidades;
    private TextView tvSinUnidades;
    private MaterialButton btnCambiar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_lista_unidades);

        rvUnidades = findViewById(R.id.rvUnidades);

        tvSinUnidades = findViewById(R.id.tvSinUnidades);

        btnCambiar = findViewById(
                R.id.btnCambiarPreferencias
        );

        rvUnidades.setLayoutManager(
                new LinearLayoutManager(this)
        );

        btnCambiar.setOnClickListener(v -> {

            Intent intent = new Intent(
                    this,
                    SeleccionIdiomaActivity.class
            );

            startActivity(intent);

        });
    }

    @Override
    protected void onResume() {

        super.onResume();

        cargarUnidadesSegunPreferencias();
    }

    private void cargarUnidadesSegunPreferencias() {

        PreferenciasAprendizaje preferencias =
                new PreferenciasAprendizaje(this);

        String idioma = preferencias.obtenerIdioma();

        String nivel = normalizarNivelPreferido(
                preferencias.obtenerNivel()
        );

        List<Unidad> disponibles = new ArrayList<>();

        for (Unidad unidad : DatosEjemplo.obtenerUnidades()) {

            boolean coincideIdioma =
                    idioma == null
                            || idioma.trim().isEmpty()
                            || unidad.getIdioma().equalsIgnoreCase(
                            idioma.trim()
                    );

            boolean coincideNivel =
                    nivel.isEmpty()
                            || unidad.getNivel().equalsIgnoreCase(
                            nivel
                    );

            if (coincideIdioma && coincideNivel) {

                disponibles.add(unidad);
            }
        }

        if (disponibles.isEmpty()) {

            String filtroIdioma =
                    idioma == null || idioma.trim().isEmpty()
                            ? "todos los idiomas"
                            : idioma;

            String filtroNivel =
                    nivel.isEmpty()
                            ? "todos los niveles"
                            : nivel;

            tvSinUnidades.setText(
                    "No hay unidades para " +
                            filtroIdioma +
                            " en nivel " +
                            filtroNivel +
                            ". Cambia tus preferencias para explorar otras lecciones."
            );

            tvSinUnidades.setVisibility(View.VISIBLE);

            rvUnidades.setVisibility(View.GONE);

            btnCambiar.setVisibility(View.VISIBLE);

            return;
        }

        tvSinUnidades.setVisibility(View.GONE);

        btnCambiar.setVisibility(View.GONE);

        rvUnidades.setVisibility(View.VISIBLE);

        UnidadAdapter adapter = new UnidadAdapter(
                disponibles,
                unidad -> {

                    Intent intent = new Intent(
                            ListaUnidadesActivity.this,
                            DetalleUnidadActivity.class
                    );

                    intent.putExtra(
                            "titulo",
                            unidad.getTitulo()
                    );

                    intent.putExtra(
                            "idioma",
                            unidad.getIdioma()
                    );

                    intent.putExtra(
                            "descripcion",
                            unidad.getDescripcion()
                    );

                    intent.putExtra(
                            "nivel",
                            unidad.getNivel()
                    );

                    intent.putExtra(
                            "cantidad",
                            unidad.getCantidadPalabras()
                    );

                    startActivity(intent);
                }
        );

        rvUnidades.setAdapter(adapter);
    }

    private String normalizarNivelPreferido(String valor) {

        if (valor == null || valor.trim().isEmpty()) {
            return "";
        }

        String nivel = valor.toLowerCase(Locale.ROOT);

        if (nivel.startsWith("principiante")) {
            return "Básico";
        }

        if (nivel.startsWith("intermedio")) {
            return "Intermedio";
        }

        if (nivel.startsWith("avanzado")) {
            return "Avanzado";
        }

        return valor.trim();
    }
}

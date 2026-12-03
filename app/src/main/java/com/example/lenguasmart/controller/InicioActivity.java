package com.example.lenguasmart.controller;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class InicioActivity extends AppCompatActivity {

    private Button btnRegistroInicio;
    private Button btnSeleccionIdioma;
    private Button btnUnidades;
    private Button btnProgreso;
    private Button btnUsuarios;
    private Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_inicio);

        inicializarVistas();
        configurarNavegacion();
    }

    private void inicializarVistas() {

        btnRegistroInicio =
                findViewById(R.id.btnRegistroInicio);

        btnSeleccionIdioma =
                findViewById(R.id.btnSeleccionIdioma);

        btnUnidades =
                findViewById(R.id.btnUnidades);

        btnProgreso =
                findViewById(R.id.btnProgreso);

        btnUsuarios =
                findViewById(R.id.btnUsuarios);

        btnCerrarSesion =
                findViewById(R.id.btnCerrarSesion);

        if (btnCerrarSesion != null) {
            btnCerrarSesion.setVisibility(View.GONE);
        }
    }

    private void configurarNavegacion() {

        btnRegistroInicio.setOnClickListener(v ->
                abrirActividad(RegistroActivity.class)
        );

        btnSeleccionIdioma.setOnClickListener(v ->
                abrirActividad(SeleccionIdiomaActivity.class)
        );

        btnUnidades.setOnClickListener(v ->
                abrirActividad(ListaUnidadesActivity.class)
        );

        btnProgreso.setOnClickListener(v ->
                abrirActividad(ProgresoActivity.class)
        );

        if (btnUsuarios != null) {
            btnUsuarios.setOnClickListener(v ->
                    abrirActividad(UsuariosActivity.class)
            );
        }

        BottomNavigationView navInferior =
                findViewById(R.id.navInferior);

        if (navInferior != null) {

            navInferior.setOnItemSelectedListener(item -> {

                int itemId = item.getItemId();

                if (itemId == R.id.navInicio) {
                    return true;
                }

                if (itemId == R.id.navIdiomas) {
                    abrirActividad(SeleccionIdiomaActivity.class);
                    return true;
                }

                if (itemId == R.id.navUnidades) {
                    abrirActividad(ListaUnidadesActivity.class);
                    return true;
                }

                if (itemId == R.id.navProgreso) {
                    abrirActividad(ProgresoActivity.class);
                    return true;
                }

                return false;
            });
        }
    }

    private void abrirActividad(Class<?> actividad) {

        Intent intent = new Intent(
                InicioActivity.this,
                actividad
        );

        startActivity(intent);
    }
}

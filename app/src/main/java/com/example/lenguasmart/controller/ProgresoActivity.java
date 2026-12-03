package com.example.lenguasmart.controller;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.database.ProgresoEntity;
import com.example.lenguasmart.repository.ProgresoRepository;
import com.example.lenguasmart.view.ProgresoAdapter;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProgresoActivity extends AppCompatActivity
        implements ProgresoAdapter.Listener {

    private EditText etUnidad;
    private RadioGroup rgDificultad;
    private CheckBox checkRepetir;

    private TextView tvSinProgreso;
    private RecyclerView rvHistorial;

    private Button btnGuardar;
    private Button btnActualizar;
    private Button btnCancelar;

    private ProgresoRepository repository;
    private ProgresoAdapter adapter;

    private int usuarioId;
    private int progresoSeleccionadoId = -1;

    private boolean actividadActiva = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_progreso);

        inicializarVistas();

        SharedPreferences sesion =
                getSharedPreferences(
                        "LenguaSmartSesion",
                        MODE_PRIVATE
                );

        long idGuardado = sesion.getLong(
                "usuario_id",
                -1
        );

        if (idGuardado <= 0 ||
                idGuardado > Integer.MAX_VALUE) {

            Toast.makeText(
                    this,
                    "Debes registrarte para guardar tu progreso",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        usuarioId = (int) idGuardado;

        repository = new ProgresoRepository(
                LenguaSmartDatabase
                        .getDatabase(this)
                        .progresoDao()
        );

        adapter = new ProgresoAdapter(this);

        rvHistorial.setLayoutManager(
                new LinearLayoutManager(this)
        );

        rvHistorial.setAdapter(adapter);

        rvHistorial.setNestedScrollingEnabled(false);

        String unidadInicial =
                getIntent().getStringExtra(
                        "unidad_seleccionada"
                );

        if (unidadInicial != null &&
                !unidadInicial.trim().isEmpty()) {

            etUnidad.setText(unidadInicial);
        }

        actividadActiva = true;

        btnGuardar.setOnClickListener(
                v -> guardarProgreso()
        );

        btnActualizar.setOnClickListener(
                v -> actualizarProgreso()
        );

        btnCancelar.setOnClickListener(
                v -> cancelarEdicion()
        );

        mostrarHistorial();
    }

    private void inicializarVistas() {

        etUnidad = findViewById(R.id.etUnidad);

        rgDificultad = findViewById(
                R.id.rgDificultad
        );

        checkRepetir = findViewById(
                R.id.checkRepetir
        );

        tvSinProgreso = findViewById(
                R.id.tvSinProgreso
        );

        rvHistorial = findViewById(
                R.id.rvHistorialProgreso
        );

        btnGuardar = findViewById(
                R.id.btnGuardarProgreso
        );

        btnActualizar = findViewById(
                R.id.btnActualizarProgreso
        );

        btnCancelar = findViewById(
                R.id.btnCancelarEdicionProgreso
        );
    }

    private String obtenerDificultad() {

        int seleccionado =
                rgDificultad.getCheckedRadioButtonId();

        if (seleccionado == -1) {
            return null;
        }

        RadioButton radio = findViewById(
                seleccionado
        );

        return radio == null
                ? null
                : radio.getText().toString();
    }

    private boolean validarFormulario() {

        if (etUnidad.getText().toString()
                .trim().isEmpty()) {

            etUnidad.setError(
                    "Escribe la unidad practicada"
            );

            etUnidad.requestFocus();

            return false;
        }

        if (obtenerDificultad() == null) {

            Toast.makeText(
                    this,
                    "Selecciona una dificultad",
                    Toast.LENGTH_SHORT
            ).show();

            return false;
        }

        return true;
    }

    private void guardarProgreso() {

        if (!validarFormulario()) {
            return;
        }

        String fecha = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date());

        ProgresoEntity progreso = new ProgresoEntity(
                usuarioId,
                etUnidad.getText().toString().trim(),
                obtenerDificultad(),
                checkRepetir.isChecked(),
                fecha
        );

        btnGuardar.setEnabled(false);

        repository.guardar(
                progreso,
                (exitoso, mensaje) -> {

                    if (!actividadActiva ||
                            isFinishing() ||
                            isDestroyed()) {
                        return;
                    }

                    btnGuardar.setEnabled(true);

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        limpiarFormulario();

                        mostrarHistorial();
                    }
                }
        );
    }

    private void actualizarProgreso() {

        if (progresoSeleccionadoId <= 0 ||
                !validarFormulario()) {
            return;
        }

        btnActualizar.setEnabled(false);

        repository.actualizar(
                progresoSeleccionadoId,
                usuarioId,
                etUnidad.getText().toString().trim(),
                obtenerDificultad(),
                checkRepetir.isChecked(),
                (exitoso, mensaje) -> {

                    if (!actividadActiva ||
                            isFinishing() ||
                            isDestroyed()) {
                        return;
                    }

                    btnActualizar.setEnabled(true);

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        cancelarEdicion();

                        mostrarHistorial();
                    }
                }
        );
    }

    @Override
    public void onEditar(ProgresoEntity progreso) {

        if (progreso.getDificultad() != null &&
                progreso.getDificultad()
                        .startsWith("Resultado:")) {

            Toast.makeText(
                    this,
                    "Para modificar una calificación, vuelve a realizar la evaluación.",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        progresoSeleccionadoId = progreso.getId();

        etUnidad.setText(
                progreso.getUnidad()
        );

        checkRepetir.setChecked(
                progreso.isNecesitaRepetir()
        );

        for (int i = 0;
             i < rgDificultad.getChildCount();
             i++) {

            View child = rgDificultad.getChildAt(i);

            if (child instanceof RadioButton) {

                RadioButton radio =
                        (RadioButton) child;

                radio.setChecked(
                        radio.getText()
                                .toString()
                                .equals(progreso.getDificultad())
                );
            }
        }

        btnGuardar.setVisibility(View.GONE);

        btnActualizar.setVisibility(View.VISIBLE);

        btnCancelar.setVisibility(View.VISIBLE);

        etUnidad.requestFocus();

        ScrollView scroll = findViewById(
                R.id.scrollProgreso
        );

        if (scroll != null) {
            scroll.smoothScrollTo(0, 0);
        }

        Toast.makeText(
                this,
                "Editando práctica #" + progreso.getId(),
                Toast.LENGTH_SHORT
        ).show();
    }

    @Override
    public void onEliminar(ProgresoEntity progreso) {

        AlertDialog dialog =
                new AlertDialog.Builder(this)
                        .setTitle("Eliminar práctica")
                        .setMessage(
                                "¿Deseas eliminar el registro de ‘" +
                                        progreso.getUnidad() +
                                        "’?"
                        )
                        .setNegativeButton(
                                "Cancelar",
                                (d, w) -> d.dismiss()
                        )
                        .setPositiveButton(
                                "Eliminar",
                                (d, w) ->
                                        confirmarEliminacion(progreso)
                        )
                        .create();

        dialog.setOnShowListener(v -> {

            dialog.getButton(
                    AlertDialog.BUTTON_POSITIVE
            ).setTextColor(
                    getColor(R.color.ls_danger)
            );
        });

        dialog.show();
    }

    private void confirmarEliminacion(
            ProgresoEntity progreso) {

        repository.eliminar(
                progreso.getId(),
                usuarioId,
                (exitoso, mensaje) -> {

                    if (!actividadActiva ||
                            isFinishing() ||
                            isDestroyed()) {
                        return;
                    }

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        if (progresoSeleccionadoId ==
                                progreso.getId()) {

                            cancelarEdicion();
                        }

                        mostrarHistorial();
                    }
                }
        );
    }

    private void cancelarEdicion() {

        progresoSeleccionadoId = -1;

        limpiarFormulario();

        btnGuardar.setVisibility(View.VISIBLE);

        btnActualizar.setVisibility(View.GONE);

        btnCancelar.setVisibility(View.GONE);
    }

    private void mostrarHistorial() {

        if (repository == null ||
                !actividadActiva) {
            return;
        }

        tvSinProgreso.setText(
                "Cargando historial..."
        );

        tvSinProgreso.setVisibility(View.VISIBLE);

        repository.obtenerPorUsuario(
                usuarioId,
                registros -> {

                    if (!actividadActiva ||
                            isFinishing() ||
                            isDestroyed()) {
                        return;
                    }

                    if (registros == null) {

                        adapter.actualizar(null);

                        rvHistorial.setVisibility(View.GONE);

                        tvSinProgreso.setText(
                                "No se pudo cargar el historial. Inténtalo nuevamente."
                        );

                        tvSinProgreso.setVisibility(
                                View.VISIBLE
                        );

                        return;
                    }

                    adapter.actualizar(registros);

                    boolean vacio = registros.isEmpty();

                    tvSinProgreso.setVisibility(
                            vacio ? View.VISIBLE : View.GONE
                    );

                    rvHistorial.setVisibility(
                            vacio ? View.GONE : View.VISIBLE
                    );

                    if (vacio) {

                        tvSinProgreso.setText(
                                "Aún no tienes prácticas guardadas. Registra tu primera actividad."
                        );
                    }
                }
        );
    }

    private void limpiarFormulario() {

        etUnidad.setText("");

        rgDificultad.clearCheck();

        checkRepetir.setChecked(false);
    }

    @Override
    protected void onDestroy() {

        actividadActiva = false;

        if (repository != null) {
            repository.cerrar();
        }

        super.onDestroy();
    }
}

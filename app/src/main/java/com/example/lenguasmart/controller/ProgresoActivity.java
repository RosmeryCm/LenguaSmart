package com.example.lenguasmart.controller;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.database.ProgresoEntity;
import com.example.lenguasmart.repository.ProgresoRepository;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class ProgresoActivity extends AppCompatActivity {

    private EditText etUnidad;
    private RadioGroup rgDificultad;
    private CheckBox checkRepetir;
    private TextView tvHistorial;
    private Button btnGuardarProgreso;

    private ProgresoRepository progresoRepository;

    private int usuarioId;
    private boolean actividadActiva = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);

        etUnidad = findViewById(R.id.etUnidad);
        rgDificultad = findViewById(R.id.rgDificultad);
        checkRepetir = findViewById(R.id.checkRepetir);
        tvHistorial = findViewById(R.id.tvHistorial);
        btnGuardarProgreso = findViewById(R.id.btnGuardarProgreso);

        SharedPreferences sesion = getSharedPreferences(
                "LenguaSmartSesion",
                MODE_PRIVATE
        );

        long idGuardado = sesion.getLong("usuario_id", -1);

        if (idGuardado <= 0 || idGuardado > Integer.MAX_VALUE) {

            Toast.makeText(
                    this,
                    "Debes registrarte para guardar tu progreso",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        usuarioId = (int) idGuardado;

        progresoRepository = new ProgresoRepository(
                LenguaSmartDatabase.getDatabase(this).progresoDao()
        );

        actividadActiva = true;

        mostrarHistorial();

        btnGuardarProgreso.setOnClickListener(
                v -> guardarProgreso()
        );
    }

    private void guardarProgreso() {

        String unidad = etUnidad.getText().toString().trim();

        if (unidad.isEmpty()) {
            etUnidad.setError("Escribe la unidad practicada");
            etUnidad.requestFocus();
            return;
        }

        int idSeleccionado = rgDificultad.getCheckedRadioButtonId();

        if (idSeleccionado == -1) {

            Toast.makeText(
                    this,
                    "Selecciona una dificultad",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        RadioButton radio = findViewById(idSeleccionado);

        String dificultad = radio.getText().toString();

        boolean repetir = checkRepetir.isChecked();

        String fecha = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date());

        ProgresoEntity progreso = new ProgresoEntity(
                usuarioId,
                unidad,
                dificultad,
                repetir,
                fecha
        );

        btnGuardarProgreso.setEnabled(false);

        progresoRepository.guardar(
                progreso,
                (exitoso, mensaje) -> {

                    if (!actividadActiva || isFinishing() || isDestroyed()) {
                        return;
                    }

                    btnGuardarProgreso.setEnabled(true);

                    Toast.makeText(
                            ProgresoActivity.this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        etUnidad.setText("");
                        rgDificultad.clearCheck();
                        checkRepetir.setChecked(false);

                        mostrarHistorial();
                    }
                }
        );
    }

    private void mostrarHistorial() {

        if (progresoRepository == null || !actividadActiva) {
            return;
        }

        progresoRepository.obtenerPorUsuario(
                usuarioId,
                registros -> {

                    if (!actividadActiva || isFinishing() || isDestroyed()) {
                        return;
                    }

                    if (registros == null) {

                        tvHistorial.setText(
                                "No se pudo cargar el historial."
                        );

                        return;
                    }

                    if (registros.isEmpty()) {

                        tvHistorial.setText(
                                "Todavía no tienes registros."
                        );

                        return;
                    }

                    StringBuilder historial = new StringBuilder();

                    for (ProgresoEntity p : registros) {

                        historial.append("Unidad: ")
                                .append(p.getUnidad())
                                .append("\nDificultad: ")
                                .append(p.getDificultad())
                                .append("\nNecesita repetir: ")
                                .append(
                                        p.isNecesitaRepetir()
                                                ? "Sí" : "No"
                                )
                                .append("\nFecha: ")
                                .append(p.getFecha())
                                .append("\n\n");
                    }

                    tvHistorial.setText(historial.toString());
                }
        );
    }

    @Override
    protected void onDestroy() {

        actividadActiva = false;

        if (progresoRepository != null) {
            progresoRepository.cerrar();
        }

        super.onDestroy();
    }
}

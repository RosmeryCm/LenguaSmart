package com.example.lenguasmart.controller;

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
import com.example.lenguasmart.model.Progreso;
import com.example.lenguasmart.model.ProgresoPreferencias;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ProgresoActivity extends AppCompatActivity {

    private EditText etUnidad;
    private RadioGroup rgDificultad;
    private CheckBox checkRepetir;
    private TextView tvHistorial;

    private ProgresoPreferencias almacenamiento;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_progreso);

        almacenamiento = new ProgresoPreferencias(this);

        etUnidad = findViewById(R.id.etUnidad);
        rgDificultad = findViewById(R.id.rgDificultad);
        checkRepetir = findViewById(R.id.checkRepetir);
        tvHistorial = findViewById(R.id.tvHistorial);

        Button btnGuardar = findViewById(R.id.btnGuardarProgreso);

        mostrarHistorial();

        btnGuardar.setOnClickListener(v -> guardarProgreso());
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
            Toast.makeText(this,
                    "Selecciona una dificultad",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton radio = findViewById(idSeleccionado);

        String dificultad = radio.getText().toString();

        boolean repetir = checkRepetir.isChecked();

        String fecha = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date());

        Progreso progreso = new Progreso(
                unidad,
                dificultad,
                repetir,
                fecha
        );

        almacenamiento.guardar(progreso);

        Toast.makeText(this,
                "Progreso guardado correctamente",
                Toast.LENGTH_SHORT).show();

        etUnidad.setText("");
        rgDificultad.clearCheck();
        checkRepetir.setChecked(false);

        mostrarHistorial();
    }

    private void mostrarHistorial() {

        List<Progreso> registros =
                almacenamiento.obtenerRegistros();

        if (registros.isEmpty()) {
            tvHistorial.setText(
                    "Todavía no tienes registros."
            );
            return;
        }

        StringBuilder historial = new StringBuilder();

        for (int i = registros.size() - 1; i >= 0; i--) {

            Progreso p = registros.get(i);

            historial.append("Unidad: ")
                    .append(p.getUnidad())
                    .append("\nDificultad: ")
                    .append(p.getDificultad())
                    .append("\nNecesita repetir: ")
                    .append(p.isNecesitaRepetir() ? "Sí" : "No")
                    .append("\nFecha: ")
                    .append(p.getFecha())
                    .append("\n\n");
        }

        tvHistorial.setText(historial.toString());
    }
}



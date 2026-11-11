package com.example.lenguasmart.controller;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.example.lenguasmart.model.PreferenciasAprendizaje;

public class SeleccionIdiomaActivity extends AppCompatActivity {

    private Spinner spIdioma;
    private RadioGroup rgNivel;
    private CheckBox checkMeta;
    private Switch switchPronunciacion;
    private PreferenciasAprendizaje preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_seleccion_idioma);

        preferencias = new PreferenciasAprendizaje(this);

        spIdioma = findViewById(R.id.spIdioma);
        rgNivel = findViewById(R.id.rgNivel);
        checkMeta = findViewById(R.id.checkMeta);
        switchPronunciacion = findViewById(R.id.switchPronunciacion);

        Button btnContinuar = findViewById(R.id.btnContinuar);

        String[] idiomas = {
                "Selecciona un idioma",
                "Inglés",
                "Francés",
                "Portugués",
                "Italiano"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                idiomas
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spIdioma.setAdapter(adapter);

        cargarPreferencias();

        btnContinuar.setOnClickListener(v -> guardarSeleccion());
    }

    private void guardarSeleccion() {

        if (spIdioma.getSelectedItemPosition() == 0) {
            Toast.makeText(this,
                    "Selecciona un idioma",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int idSeleccionado = rgNivel.getCheckedRadioButtonId();

        if (idSeleccionado == -1) {
            Toast.makeText(this,
                    "Selecciona tu nivel",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        RadioButton radioSeleccionado =
                findViewById(idSeleccionado);

        String idioma = spIdioma.getSelectedItem().toString();
        String nivel = radioSeleccionado.getText().toString();

        boolean metaDiaria = checkMeta.isChecked();
        boolean pronunciacion = switchPronunciacion.isChecked();

        preferencias.guardarConfiguracion(
                idioma,
                nivel,
                metaDiaria,
                pronunciacion
        );

        Toast.makeText(this,
                "Preferencias guardadas correctamente",
                Toast.LENGTH_LONG).show();

        finish();
    }

    private void cargarPreferencias() {

        String idiomaGuardado = preferencias.obtenerIdioma();

        if (!idiomaGuardado.isEmpty()) {
            ArrayAdapter adapter =
                    (ArrayAdapter) spIdioma.getAdapter();

            int posicion = adapter.getPosition(idiomaGuardado);

            if (posicion >= 0) {
                spIdioma.setSelection(posicion);
            }
        }

        String nivelGuardado = preferencias.obtenerNivel();

        for (int i = 0; i < rgNivel.getChildCount(); i++) {

            RadioButton radio =
                    (RadioButton) rgNivel.getChildAt(i);

            if (radio.getText().toString().equals(nivelGuardado)) {
                radio.setChecked(true);
                break;
            }
        }

        checkMeta.setChecked(preferencias.obtenerMetaDiaria());

        switchPronunciacion.setChecked(
                preferencias.obtenerPronunciacion()
        );
    }
}



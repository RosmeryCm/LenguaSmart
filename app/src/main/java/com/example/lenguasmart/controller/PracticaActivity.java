package com.example.lenguasmart.controller;

import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.database.ProgresoEntity;
import com.example.lenguasmart.model.BancoPreguntas;
import com.example.lenguasmart.model.Pregunta;
import com.example.lenguasmart.model.PreferenciasAprendizaje;
import com.example.lenguasmart.repository.ProgresoRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import android.speech.tts.TextToSpeech;

public class PracticaActivity extends AppCompatActivity {

    private TextView tvUnidad;
    private TextView tvNumero;
    private TextView tvPregunta;
    private TextView tvRetroalimentacion;
    private TextView tvPuntaje;
    private TextView tvMensajeFinal;

    private ProgressBar barraProgreso;

    private MaterialCardView cardPregunta;
    private MaterialCardView cardResultado;

    private MaterialButton[] botonesOpciones;

    private MaterialButton btnSiguiente;
    private MaterialButton btnEscuchar;
    private MaterialButton btnVerProgreso;
    private MaterialButton btnVolverUnidades;

    private List<Pregunta> preguntas;

    private int posicion = 0;
    private int puntaje = 0;
    private boolean respondida = false;
    private boolean resultadoGuardado = false;
    private boolean actividadActiva = false;

    private String unidad;
    private String idioma;

    private int usuarioId;

    private TextToSpeech lectorVoz;
    private boolean vozDisponible = false;

    private ProgresoRepository progresoRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_practica);

        inicializarVistas();

        unidad = getIntent().getStringExtra("titulo");

        idioma = getIntent().getStringExtra("idioma");

        if (unidad == null || idioma == null) {

            Toast.makeText(
                    this,
                    "No se recibieron los datos de la unidad",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        SharedPreferences sesion =
                getSharedPreferences(
                        "LenguaSmartSesion",
                        MODE_PRIVATE
                );

        long id = sesion.getLong("usuario_id", -1);

        if (id <= 0 || id > Integer.MAX_VALUE) {

            Toast.makeText(
                    this,
                    "Debes iniciar sesión para practicar",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        usuarioId = (int) id;

        preguntas = BancoPreguntas.obtenerPreguntas(idioma);

        if (preguntas == null || preguntas.isEmpty()) {

            Toast.makeText(
                    this,
                    "No existen preguntas para este idioma",
                    Toast.LENGTH_LONG
            ).show();

            finish();
            return;
        }

        progresoRepository = new ProgresoRepository(
                LenguaSmartDatabase.getDatabase(this)
                        .progresoDao()
        );

        actividadActiva = true;

        tvUnidad.setText(unidad);

        barraProgreso.setMax(preguntas.size());

        configurarBotones();

        configurarPronunciacion();

        mostrarPregunta();
    }

    private void inicializarVistas() {

        tvUnidad = findViewById(R.id.tvNombreUnidadPractica);
        tvNumero = findViewById(R.id.tvNumeroPregunta);
        tvPregunta = findViewById(R.id.tvPregunta);

        tvRetroalimentacion =
                findViewById(R.id.tvRetroalimentacion);

        tvPuntaje = findViewById(R.id.tvPuntajeFinal);
        tvMensajeFinal = findViewById(R.id.tvMensajeFinal);

        barraProgreso =
                findViewById(R.id.barraProgresoPregunta);

        cardPregunta = findViewById(R.id.cardPregunta);
        cardResultado = findViewById(R.id.cardResultado);

        botonesOpciones = new MaterialButton[]{
                findViewById(R.id.btnOpcion1),
                findViewById(R.id.btnOpcion2),
                findViewById(R.id.btnOpcion3),
                findViewById(R.id.btnOpcion4)
        };

        btnSiguiente =
                findViewById(R.id.btnSiguientePregunta);

        btnEscuchar =
                findViewById(R.id.btnEscuchar);

        btnVerProgreso =
                findViewById(R.id.btnVerProgreso);

        btnVolverUnidades =
                findViewById(R.id.btnVolverUnidades);
    }

    private void configurarBotones() {

        for (int i = 0; i < botonesOpciones.length; i++) {

            final int indice = i;

            botonesOpciones[i].setOnClickListener(
                    v -> comprobarRespuesta(indice)
            );
        }

        btnSiguiente.setOnClickListener(v ->
                siguientePregunta()
        );

        btnVerProgreso.setOnClickListener(v -> {

            startActivity(
                    new Intent(
                            this,
                            ProgresoActivity.class
                    )
            );

            finish();
        });

        btnVolverUnidades.setOnClickListener(v -> finish());
    }

    private void configurarPronunciacion() {

        PreferenciasAprendizaje preferencias =
                new PreferenciasAprendizaje(this);

        boolean activada =
                preferencias.obtenerPronunciacion();

        btnEscuchar.setVisibility(
                activada ? View.VISIBLE : View.GONE
        );

        if (activada) {

            lectorVoz = new TextToSpeech(
                    this,
                    estado -> {

                        if (estado == TextToSpeech.SUCCESS) {

                            Locale locale = obtenerLocale();

                            int resultado =
                                    lectorVoz.setLanguage(locale);

                            vozDisponible =
                                    resultado != TextToSpeech.LANG_MISSING_DATA
                                            && resultado != TextToSpeech.LANG_NOT_SUPPORTED;

                            if (!vozDisponible && actividadActiva) {

                                Toast.makeText(
                                        this,
                                        "Instala los datos de voz del idioma seleccionado",
                                        Toast.LENGTH_LONG
                                ).show();
                            }
                        }
                    }
            );

            btnEscuchar.setOnClickListener(v ->
                    escucharPregunta()
            );
        }
    }

    private Locale obtenerLocale() {

        switch (idioma.toLowerCase(Locale.ROOT)) {

            case "inglés":
            case "ingles":
                return Locale.US;

            case "francés":
            case "frances":
                return Locale.FRANCE;

            case "portugués":
            case "portugues":
                return new Locale("pt", "BR");

            case "italiano":
                return Locale.ITALY;

            default:
                return new Locale("es", "PE");
        }
    }

    private void escucharPregunta() {

        if (lectorVoz == null || !vozDisponible) {

            Toast.makeText(
                    this,
                    "La pronunciación todavía no está disponible",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Pregunta pregunta = preguntas.get(posicion);

        lectorVoz.speak(
                pregunta.getTextoParaPronunciar(),
                TextToSpeech.QUEUE_FLUSH,
                null,
                "lenguasmart_pronunciacion"
        );
    }

    private void mostrarPregunta() {

        respondida = false;

        Pregunta pregunta = preguntas.get(posicion);

        tvNumero.setText(
                "Pregunta " + (posicion + 1) +
                        " de " + preguntas.size()
        );

        barraProgreso.setProgress(posicion + 1);

        tvPregunta.setText(pregunta.getEnunciado());

        String[] opciones = pregunta.getOpciones();

        for (int i = 0; i < botonesOpciones.length; i++) {

            MaterialButton boton = botonesOpciones[i];

            boton.setText(opciones[i]);

            boton.setEnabled(true);

            cambiarColor(
                    boton,
                    R.color.ls_sky_light,
                    R.color.ls_text_primary
            );
        }

        tvRetroalimentacion.setVisibility(View.GONE);

        btnSiguiente.setVisibility(View.GONE);
    }

    private void comprobarRespuesta(int seleccionada) {

        if (respondida) {
            return;
        }

        respondida = true;

        Pregunta pregunta = preguntas.get(posicion);

        int correcta = pregunta.getIndiceCorrecto();

        boolean acierto = seleccionada == correcta;

        if (acierto) {
            puntaje++;
        }

        for (MaterialButton boton : botonesOpciones) {
            boton.setEnabled(false);
        }

        cambiarColor(
                botonesOpciones[correcta],
                R.color.ls_success,
                R.color.white
        );

        if (!acierto) {

            cambiarColor(
                    botonesOpciones[seleccionada],
                    R.color.ls_danger,
                    R.color.white
            );
        }

        if (acierto) {

            tvRetroalimentacion.setText(
                    "¡Correcto! Muy bien.\n\n" +
                            pregunta.getExplicacion()
            );

        } else {

            tvRetroalimentacion.setText(
                    "Respuesta incorrecta.\n\n" +
                            "La respuesta correcta es: " +
                            pregunta.getOpciones()[correcta] +
                            "\n\n" +
                            pregunta.getExplicacion()
            );
        }

        tvRetroalimentacion.setVisibility(View.VISIBLE);

        btnSiguiente.setText(
                posicion == preguntas.size() - 1
                        ? "Ver mi resultado"
                        : "Siguiente pregunta"
        );

        btnSiguiente.setVisibility(View.VISIBLE);
    }

    private void siguientePregunta() {

        if (!respondida) {
            return;
        }

        if (posicion < preguntas.size() - 1) {

            posicion++;

            mostrarPregunta();

        } else {

            mostrarResultado();
        }
    }

    private void cambiarColor(
            MaterialButton boton,
            int fondo,
            int texto) {

        boton.setBackgroundTintList(
                ColorStateList.valueOf(
                        ContextCompat.getColor(this, fondo)
                )
        );

        boton.setTextColor(
                ContextCompat.getColor(this, texto)
        );
    }

    private void mostrarResultado() {

        cardPregunta.setVisibility(View.GONE);

        cardResultado.setVisibility(View.VISIBLE);

        int porcentaje =
                (puntaje * 100) / preguntas.size();

        tvPuntaje.setText(
                puntaje + " / " + preguntas.size()
        );

        String mensaje;

        if (porcentaje >= 80) {

            mensaje = "¡Excelente trabajo! Dominas muy bien esta práctica.";

        } else if (porcentaje >= 60) {

            mensaje = "¡Buen esfuerzo! Continúa practicando para mejorar.";

        } else {

            mensaje = "Sigue practicando. Puedes repetir esta unidad y aprender de tus errores.";
        }

        tvMensajeFinal.setText(
                mensaje + "\n\nResultado: " + porcentaje + "%"
        );

        guardarResultado(porcentaje);
    }

    private void guardarResultado(int porcentaje) {

        if (resultadoGuardado) {
            return;
        }

        resultadoGuardado = true;

        String fecha = new SimpleDateFormat(
                "dd/MM/yyyy HH:mm",
                Locale.getDefault()
        ).format(new Date());

        String resultado =
                puntaje + "/" + preguntas.size() +
                        " correctas (" + porcentaje + "%)";

        ProgresoEntity registro = new ProgresoEntity(
                usuarioId,
                unidad,
                "Resultado: " + resultado,
                puntaje < 3,
                fecha
        );

        progresoRepository.guardar(
                registro,
                (exitoso, mensaje) -> {

                    if (!actividadActiva ||
                            isFinishing() ||
                            isDestroyed()) {
                        return;
                    }

                    Toast.makeText(
                            this,
                            exitoso
                                    ? "Tu resultado se guardó correctamente"
                                    : "No se pudo guardar tu resultado",
                            Toast.LENGTH_LONG
                    ).show();
                }
        );
    }

    @Override
    protected void onDestroy() {

        actividadActiva = false;

        if (lectorVoz != null) {
            lectorVoz.stop();
            lectorVoz.shutdown();
        }

        if (progresoRepository != null) {
            progresoRepository.cerrar();
        }

        super.onDestroy();
    }
}

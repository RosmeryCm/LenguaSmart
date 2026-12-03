package com.example.lenguasmart.model;

public class Pregunta {

    private final String enunciado;
    private final String[] opciones;
    private final int indiceCorrecto;
    private final String explicacion;
    private final String textoPronunciar;

    public Pregunta(
            String enunciado,
            String[] opciones,
            int indiceCorrecto,
            String explicacion) {

        this(
                enunciado,
                opciones,
                indiceCorrecto,
                explicacion,
                opciones[indiceCorrecto]
        );
    }

    public Pregunta(
            String enunciado,
            String[] opciones,
            int indiceCorrecto,
            String explicacion,
            String textoPronunciar) {

        if (opciones == null || opciones.length != 4) {
            throw new IllegalArgumentException(
                    "Cada pregunta debe tener cuatro opciones."
            );
        }

        if (indiceCorrecto < 0 ||
                indiceCorrecto >= opciones.length) {
            throw new IllegalArgumentException(
                    "Respuesta correcta inválida."
            );
        }

        this.enunciado = enunciado;
        this.opciones = opciones.clone();
        this.indiceCorrecto = indiceCorrecto;
        this.explicacion = explicacion;
        this.textoPronunciar = textoPronunciar;
    }

    public String getEnunciado() {
        return enunciado;
    }

    public String[] getOpciones() {
        return opciones.clone();
    }

    public int getIndiceCorrecto() {
        return indiceCorrecto;
    }

    public String getExplicacion() {
        return explicacion;
    }

    public String getTextoParaPronunciar() {
        return textoPronunciar;
    }
}

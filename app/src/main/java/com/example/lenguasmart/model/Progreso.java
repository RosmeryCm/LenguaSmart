
package com.example.lenguasmart.model;

public class Progreso {

    private String unidad;
    private String dificultad;
    private boolean necesitaRepetir;
    private String fecha;

    public Progreso(String unidad, String dificultad,
                    boolean necesitaRepetir, String fecha) {
        this.unidad = unidad;
        this.dificultad = dificultad;
        this.necesitaRepetir = necesitaRepetir;
        this.fecha = fecha;
    }

    public String getUnidad() {
        return unidad;
    }

    public String getDificultad() {
        return dificultad;
    }

    public boolean isNecesitaRepetir() {
        return necesitaRepetir;
    }

    public String getFecha() {
        return fecha;
    }
}



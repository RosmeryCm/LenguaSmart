package com.example.lenguasmart.model;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenciasAprendizaje {

    private static final String ARCHIVO = "LenguaSmartPreferencias";

    private final SharedPreferences preferencias;

    public PreferenciasAprendizaje(Context context) {
        preferencias = context.getSharedPreferences(
                ARCHIVO,
                Context.MODE_PRIVATE
        );
    }

    public void guardarConfiguracion(
            String idioma,
            String nivel,
            boolean metaDiaria,
            boolean pronunciacion) {

        preferencias.edit()
                .putString("idioma", idioma)
                .putString("nivel", nivel)
                .putBoolean("metaDiaria", metaDiaria)
                .putBoolean("pronunciacion", pronunciacion)
                .apply();
    }

    public String obtenerIdioma() {
        return preferencias.getString("idioma", "");
    }

    public String obtenerNivel() {
        return preferencias.getString("nivel", "");
    }

    public boolean obtenerMetaDiaria() {
        return preferencias.getBoolean("metaDiaria", false);
    }

    public boolean obtenerPronunciacion() {
        return preferencias.getBoolean("pronunciacion", false);
    }

    public void eliminarPreferencias() {
        preferencias.edit().clear().apply();
    }
}

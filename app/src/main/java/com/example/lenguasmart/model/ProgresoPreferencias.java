package com.example.lenguasmart.model;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class ProgresoPreferencias {

    private static final String ARCHIVO = "LenguaSmartProgreso";
    private static final String CLAVE = "registros";

    private final SharedPreferences preferencias;

    public ProgresoPreferencias(Context context) {
        preferencias = context.getSharedPreferences(
                ARCHIVO,
                Context.MODE_PRIVATE
        );
    }

    public void guardar(Progreso progreso) {

        JSONArray registros = obtenerJson();

        JSONObject objeto = new JSONObject();

        try {
            objeto.put("unidad", progreso.getUnidad());
            objeto.put("dificultad", progreso.getDificultad());
            objeto.put("repetir", progreso.isNecesitaRepetir());
            objeto.put("fecha", progreso.getFecha());

            registros.put(objeto);

            preferencias.edit()
                    .putString(CLAVE, registros.toString())
                    .apply();

        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private JSONArray obtenerJson() {

        String datos = preferencias.getString(CLAVE, "[]");

        try {
            return new JSONArray(datos);
        } catch (JSONException e) {
            return new JSONArray();
        }
    }

    public List<Progreso> obtenerRegistros() {

        List<Progreso> lista = new ArrayList<>();
        JSONArray registros = obtenerJson();

        for (int i = 0; i < registros.length(); i++) {

            try {
                JSONObject objeto = registros.getJSONObject(i);

                Progreso progreso = new Progreso(
                        objeto.getString("unidad"),
                        objeto.getString("dificultad"),
                        objeto.getBoolean("repetir"),
                        objeto.getString("fecha")
                );

                lista.add(progreso);

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        return lista;
    }
}




package com.example.lenguasmart.model;

import android.content.Context;
import android.content.SharedPreferences;

public class UsuarioPreferencias {

    private static final String ARCHIVO = "LenguaSmartUsuario";

    private final SharedPreferences preferencias;

    public UsuarioPreferencias(Context context) {
        preferencias = context.getSharedPreferences(
                ARCHIVO,
                Context.MODE_PRIVATE
        );
    }

    public void guardarUsuario(Usuario usuario) {

        SharedPreferences.Editor editor = preferencias.edit();

        editor.putString("nombre", usuario.getNombre());
        editor.putString("correo", usuario.getCorreo());

        editor.apply();
    }

    public String obtenerNombre() {
        return preferencias.getString("nombre", "");
    }

    public String obtenerCorreo() {
        return preferencias.getString("correo", "");
    }

    public boolean existeUsuario() {
        return !obtenerCorreo().isEmpty();
    }

    public void eliminarUsuario() {
        preferencias.edit().clear().apply();
    }
}



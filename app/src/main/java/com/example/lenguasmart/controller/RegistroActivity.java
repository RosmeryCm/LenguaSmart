package com.example.lenguasmart.controller;

import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.example.lenguasmart.model.Usuario;
import com.example.lenguasmart.model.UsuarioPreferencias;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etCorreo;
    private EditText etContrasena;
    private CheckBox checkTerminos;
    private UsuarioPreferencias preferencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        preferencias = new UsuarioPreferencias(this);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);
        checkTerminos = findViewById(R.id.checkTerminos);

        Button btnRegistrar = findViewById(R.id.btnRegistrar);

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {

        String nombre = etNombre.getText().toString().trim();
        String correo = etCorreo.getText().toString().trim();
        String contrasena = etContrasena.getText().toString();

        if (nombre.isEmpty()) {
            etNombre.setError("Ingresa tu nombre");
            etNombre.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            etCorreo.setError("Ingresa un correo válido");
            etCorreo.requestFocus();
            return;
        }

        if (contrasena.length() < 8) {
            etContrasena.setError(
                    "La contraseña debe tener al menos 8 caracteres"
            );
            etContrasena.requestFocus();
            return;
        }

        if (!checkTerminos.isChecked()) {
            Toast.makeText(this,
                    "Debes aceptar los términos",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Usuario usuario = new Usuario(nombre, correo);

        preferencias.guardarUsuario(usuario);

        Toast.makeText(this,
                "¡Registro completado correctamente!",
                Toast.LENGTH_LONG).show();


        finish();
    }
}



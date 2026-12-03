package com.example.lenguasmart.controller;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.repository.UsuarioRepository;

import java.util.Locale;

public class RegistroActivity extends AppCompatActivity {

    private EditText etNombre;
    private EditText etCorreo;
    private EditText etContrasena;

    private CheckBox checkTerminos;
    private Button btnRegistrar;

    private UsuarioRepository usuarioRepository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        etNombre = findViewById(R.id.etNombre);
        etCorreo = findViewById(R.id.etCorreo);
        etContrasena = findViewById(R.id.etContrasena);

        checkTerminos = findViewById(R.id.checkTerminos);
        btnRegistrar = findViewById(R.id.btnRegistrar);

        usuarioRepository = new UsuarioRepository(
                LenguaSmartDatabase.getDatabase(this).usuarioDao()
        );

        btnRegistrar.setOnClickListener(v -> registrarUsuario());
    }

    private void registrarUsuario() {

        String nombre = etNombre.getText().toString().trim();

        String correo = etCorreo.getText()
                .toString()
                .trim()
                .toLowerCase(Locale.ROOT);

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
            etContrasena.setError("Utiliza al menos 8 caracteres");
            etContrasena.requestFocus();
            return;
        }

        if (!checkTerminos.isChecked()) {
            Toast.makeText(
                    this,
                    "Debes aceptar los términos",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }

        btnRegistrar.setEnabled(false);

        usuarioRepository.registrarUsuarioConId(
                nombre,
                correo,
                contrasena,
                (exitoso, mensaje, usuarioId) -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    btnRegistrar.setEnabled(true);

                    Toast.makeText(
                            RegistroActivity.this,
                            mensaje,
                            Toast.LENGTH_LONG
                    ).show();

                    if (exitoso) {

                        SharedPreferences sesion =
                                getSharedPreferences(
                                        "LenguaSmartSesion",
                                        MODE_PRIVATE
                                );

                        sesion.edit()
                                .putLong("usuario_id", usuarioId)
                                .putString("usuario_nombre", nombre)
                                .putString("usuario_correo", correo)
                                .apply();

                        abrirInicio();
                    }
                }
        );
    }

    private void abrirInicio() {

        Intent intent = new Intent(
                RegistroActivity.this,
                InicioActivity.class
        );

        intent.addFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
        finish();
    }
}

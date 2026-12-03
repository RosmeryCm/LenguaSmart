package com.example.lenguasmart.controller;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.EditText;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lenguasmart.R;
import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.database.UsuarioEntity;
import com.example.lenguasmart.repository.UsuarioRepository;
import com.example.lenguasmart.view.UsuarioAdapter;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class UsuariosActivity extends AppCompatActivity
        implements UsuarioAdapter.UsuarioListener {

    private EditText etNombreUsuario;
    private EditText etCorreoUsuario;
    private EditText etBuscarUsuario;

    private TextView tvTotalUsuarios;
    private TextView tvSinUsuarios;

    private MaterialButton btnGuardarUsuario;
    private MaterialButton btnCancelarEdicion;

    private RecyclerView rvUsuarios;

    private UsuarioAdapter adapter;
    private UsuarioRepository repository;

    private final List<UsuarioEntity> listaCompleta =
            new ArrayList<>();

    private int usuarioSeleccionadoId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_usuarios);

        inicializarVistas();
        configurarRecyclerView();
        configurarBaseDatos();
        configurarEventos();

        cargarUsuarios();
    }

    private void inicializarVistas() {

        etNombreUsuario = findViewById(R.id.etNombreUsuario);
        etCorreoUsuario = findViewById(R.id.etCorreoUsuario);
        etBuscarUsuario = findViewById(R.id.etBuscarUsuario);

        tvTotalUsuarios = findViewById(R.id.tvTotalUsuarios);
        tvSinUsuarios = findViewById(R.id.tvSinUsuarios);

        btnGuardarUsuario = findViewById(R.id.btnGuardarUsuario);
        btnCancelarEdicion = findViewById(R.id.btnCancelarEdicion);

        rvUsuarios = findViewById(R.id.rvUsuarios);
    }

    private void configurarRecyclerView() {

        rvUsuarios.setLayoutManager(
                new LinearLayoutManager(this)
        );

        adapter = new UsuarioAdapter(this);

        rvUsuarios.setAdapter(adapter);

    }

    private void configurarBaseDatos() {

        repository = new UsuarioRepository(
                LenguaSmartDatabase
                        .getDatabase(getApplicationContext())
                        .usuarioDao()
        );
    }

    private void configurarEventos() {

        btnGuardarUsuario.setOnClickListener(v ->
                guardarUsuario()
        );

        btnCancelarEdicion.setOnClickListener(v ->
                cancelarEdicion()
        );

        etBuscarUsuario.addTextChangedListener(
                new TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s, int start,
                            int count, int after) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s, int start,
                            int before, int count) {

                        filtrarUsuarios(s.toString());
                    }

                    @Override
                    public void afterTextChanged(Editable s) {
                    }
                }
        );
    }


    private void cargarUsuarios() {

        repository.obtenerTodos(usuarios -> {

            if (isFinishing() || isDestroyed()) {
                return;
            }

            if (usuarios == null) {

                Toast.makeText(
                        this,
                        "Error al consultar usuarios",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            listaCompleta.clear();
            listaCompleta.addAll(usuarios);

            tvTotalUsuarios.setText(
                    usuarios.size() +
                            (usuarios.size() == 1
                                    ? " usuario"
                                    : " usuarios")
            );

            filtrarUsuarios(
                    etBuscarUsuario.getText().toString()
            );

        });
    }


    private void filtrarUsuarios(String texto) {

        String busqueda = texto.toLowerCase().trim();

        List<UsuarioEntity> resultado = new ArrayList<>();

        for (UsuarioEntity usuario : listaCompleta) {

            String nombre = usuario.getNombre().toLowerCase();
            String correo = usuario.getCorreo().toLowerCase();

            if (nombre.contains(busqueda) ||
                    correo.contains(busqueda)) {

                resultado.add(usuario);
            }
        }

        adapter.actualizarLista(resultado);

        boolean vacio = resultado.isEmpty();

        tvSinUsuarios.setVisibility(
                vacio ? View.VISIBLE : View.GONE
        );

        rvUsuarios.setVisibility(
                vacio ? View.GONE : View.VISIBLE
        );

        if (listaCompleta.isEmpty()) {

            tvSinUsuarios.setText(
                    "Todavía no hay usuarios registrados."
            );

        } else if (vacio) {

            tvSinUsuarios.setText(
                    "No se encontraron usuarios."
            );
        }
    }


    private void guardarUsuario() {

        String nombre = etNombreUsuario.getText()
                .toString().trim();

        String correo = etCorreoUsuario.getText()
                .toString().trim().toLowerCase();

        if (nombre.isEmpty()) {

            etNombreUsuario.setError(
                    "Ingresa el nombre completo"
            );

            etNombreUsuario.requestFocus();
            return;
        }

        if (nombre.length() < 3) {

            etNombreUsuario.setError(
                    "El nombre debe tener al menos 3 caracteres"
            );

            return;
        }

        if (correo.isEmpty() ||
                !Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {

            etCorreoUsuario.setError(
                    "Ingresa un correo válido"
            );

            etCorreoUsuario.requestFocus();
            return;
        }

        btnGuardarUsuario.setEnabled(false);

        if (usuarioSeleccionadoId == -1) {

            registrarUsuario(nombre, correo);

        } else {

            actualizarUsuario(
                    usuarioSeleccionadoId,
                    nombre,
                    correo
            );
        }
    }

    private void registrarUsuario(
            String nombre,
            String correo) {

        repository.registrarUsuarioConId(
                nombre,
                correo,
                (exitoso, mensaje, id) -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    btnGuardarUsuario.setEnabled(true);

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        limpiarFormulario();
                        cargarUsuarios();
                    }
                }
        );
    }


    @Override
    public void onEditar(UsuarioEntity usuario) {

        usuarioSeleccionadoId = usuario.getId();

        etNombreUsuario.setText(usuario.getNombre());
        etCorreoUsuario.setText(usuario.getCorreo());

        btnGuardarUsuario.setText(
                "Guardar cambios"
        );

        btnCancelarEdicion.setVisibility(
                View.VISIBLE
        );

        etNombreUsuario.requestFocus();
        ScrollView scrollUsuarios = findViewById(R.id.scrollUsuarios);
        if (scrollUsuarios != null) scrollUsuarios.smoothScrollTo(0, 0);

        Toast.makeText(
                this,
                "Editando usuario ID: " + usuario.getId(),
                Toast.LENGTH_SHORT
        ).show();
    }

    private void actualizarUsuario(
            int id,
            String nombre,
            String correo) {

        repository.actualizar(
                id,
                nombre,
                correo,
                (exitoso, mensaje) -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    btnGuardarUsuario.setEnabled(true);

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        limpiarFormulario();
                        cargarUsuarios();
                    }
                }
        );
    }


    @Override
    public void onEliminar(UsuarioEntity usuario) {

        new AlertDialog.Builder(this)
                .setTitle("Eliminar usuario")
                .setMessage(
                        "¿Estás seguro de eliminar a " +
                                usuario.getNombre() + "?"
                )
                .setNegativeButton(
                        "Cancelar",
                        (dialog, which) -> dialog.dismiss()
                )
                .setPositiveButton(
                        "Eliminar",
                        (dialog, which) ->
                                confirmarEliminacion(usuario)
                )
                .show();
    }

    private void confirmarEliminacion(
            UsuarioEntity usuario) {

        repository.eliminar(
                usuario.getId(),
                (exitoso, mensaje) -> {

                    if (isFinishing() || isDestroyed()) {
                        return;
                    }

                    Toast.makeText(
                            this,
                            mensaje,
                            Toast.LENGTH_SHORT
                    ).show();

                    if (exitoso) {

                        if (usuarioSeleccionadoId ==
                                usuario.getId()) {

                            limpiarFormulario();
                        }

                        cargarUsuarios();
                    }
                }
        );
    }


    private void cancelarEdicion() {

        limpiarFormulario();

        Toast.makeText(
                this,
                "Edición cancelada",
                Toast.LENGTH_SHORT
        ).show();
    }


    private void limpiarFormulario() {

        usuarioSeleccionadoId = -1;

        etNombreUsuario.setText("");
        etCorreoUsuario.setText("");

        etNombreUsuario.setError(null);
        etCorreoUsuario.setError(null);

        btnGuardarUsuario.setText(
                "Registrar usuario"
        );

        btnCancelarEdicion.setVisibility(
                View.GONE
        );
    }

    @Override
    protected void onDestroy() {

        if (repository != null) {
            repository.cerrar();
        }

        super.onDestroy();
    }
}

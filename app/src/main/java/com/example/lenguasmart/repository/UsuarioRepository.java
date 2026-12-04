package com.example.lenguasmart.repository;

import android.database.sqlite.SQLiteConstraintException;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

import com.example.lenguasmart.database.UsuarioDao;
import com.example.lenguasmart.database.UsuarioEntity;
import com.example.lenguasmart.security.PasswordUtils;

import java.security.GeneralSecurityException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class UsuarioRepository {

    private static final String TAG = "LenguaSmartLogin";

    public interface RegistroCallback {
        void onResultado(boolean exitoso, String mensaje, long usuarioId);
    }

    public interface OperacionCallback {
        void onResultado(boolean exitoso, String mensaje);
    }

    public interface ListaCallback {
        void onResultado(List<UsuarioEntity> usuarios);
    }

    public interface UsuarioCallback {
        void onResultado(UsuarioEntity usuario);
    }

    public interface AutenticacionCallback {
        void onResultado(
                boolean exitoso,
                UsuarioEntity usuario,
                String mensaje
        );
    }

    private final UsuarioDao usuarioDao;
    private final ExecutorService executor;
    private final Handler mainHandler;

    public UsuarioRepository(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    public void registrarUsuarioConId(
            String nombre,
            String correo,
            RegistroCallback callback) {

        String contrasenaTemporal = UUID.randomUUID().toString();

        registrarUsuarioConId(
                nombre,
                correo,
                contrasenaTemporal,
                callback
        );
    }

    public void registrarUsuarioConId(
            String nombre,
            String correo,
            String contrasena,
            RegistroCallback callback) {

        executor.execute(() -> {
            try {

                if (nombre == null || nombre.trim().isEmpty()
                        || correo == null || correo.trim().isEmpty()
                        || contrasena == null || contrasena.isEmpty()) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    "Completa todos los campos.",
                                    -1
                            )
                    );
                    return;
                }

                String nombreNormalizado = nombre.trim();

                String correoNormalizado = correo
                        .trim()
                        .toLowerCase(Locale.ROOT);

                UsuarioEntity existente =
                        usuarioDao.obtenerPorCorreo(correoNormalizado);

                if (existente != null) {
                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    "Este correo ya está registrado.",
                                    -1
                            )
                    );
                    return;
                }

                String salt = PasswordUtils.generarSalt();

                String hash = PasswordUtils.generarHash(
                        contrasena,
                        salt
                );

                UsuarioEntity usuario = new UsuarioEntity(
                        nombreNormalizado,
                        correoNormalizado,
                        hash,
                        salt
                );

                long id = usuarioDao.insertar(usuario);

                if (id <= 0) {
                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    "No se pudo guardar la cuenta.",
                                    -1
                            )
                    );
                    return;
                }

                mainHandler.post(() ->
                        callback.onResultado(
                                true,
                                "Cuenta registrada correctamente.",
                                id
                        )
                );

            } catch (SQLiteConstraintException e) {

                Log.e(TAG, "El correo ya existe o hay una restricción.", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "No se pudo guardar la cuenta. Comprueba si el correo ya existe.",
                                -1
                        )
                );

            } catch (GeneralSecurityException e) {

                Log.e(TAG, "Error al proteger la contraseña.", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "No se pudo proteger la contraseña.",
                                -1
                        )
                );

            } catch (Exception e) {

                Log.e(TAG, "ERROR REAL AL REGISTRAR USUARIO", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Error al registrar. Revisa Logcat.",
                                -1
                        )
                );
            }
        });
    }

    public void iniciarSesion(
            String correo,
            String contrasena,
            AutenticacionCallback callback) {

        executor.execute(() -> {
            try {

                if (correo == null || correo.trim().isEmpty()
                        || contrasena == null || contrasena.isEmpty()) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    null,
                                    "Ingresa tu correo y contraseña."
                            )
                    );
                    return;
                }

                String correoNormalizado = correo
                        .trim()
                        .toLowerCase(Locale.ROOT);

                UsuarioEntity usuario =
                        usuarioDao.obtenerPorCorreo(correoNormalizado);

                if (usuario == null) {
                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    null,
                                    "El correo no está registrado."
                            )
                    );
                    return;
                }

                String hashGuardado = usuario.getContrasenaHash();
                String saltGuardado = usuario.getContrasenaSalt();

                if (hashGuardado == null || hashGuardado.isEmpty()
                        || saltGuardado == null || saltGuardado.isEmpty()) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    null,
                                    "La cuenta no tiene una contraseña guardada válida."
                            )
                    );
                    return;
                }

                boolean contrasenaCorrecta = PasswordUtils.verificar(
                        contrasena,
                        saltGuardado,
                        hashGuardado
                );

                if (contrasenaCorrecta) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    true,
                                    usuario,
                                    "Bienvenido a LenguaSmart."
                            )
                    );

                } else {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    null,
                                    "La contraseña es incorrecta."
                            )
                    );
                }

            } catch (Exception e) {

                Log.e(TAG, "ERROR DETALLADO AL INICIAR SESIÓN", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                null,
                                "No se pudo iniciar sesión. Revisa Logcat."
                        )
                );
            }
        });
    }

    public void obtenerTodos(ListaCallback callback) {

        executor.execute(() -> {
            try {

                List<UsuarioEntity> usuarios =
                        usuarioDao.obtenerTodos();

                mainHandler.post(() ->
                        callback.onResultado(usuarios)
                );

            } catch (Exception e) {

                Log.e(TAG, "Error consultando usuarios.", e);

                mainHandler.post(() ->
                        callback.onResultado(null)
                );
            }
        });
    }

    public void obtenerPorId(int id, UsuarioCallback callback) {

        executor.execute(() -> {
            try {

                UsuarioEntity usuario =
                        usuarioDao.obtenerPorId(id);

                mainHandler.post(() ->
                        callback.onResultado(usuario)
                );

            } catch (Exception e) {

                Log.e(TAG, "Error consultando usuario por ID.", e);

                mainHandler.post(() ->
                        callback.onResultado(null)
                );
            }
        });
    }

    public void actualizar(
            int id,
            String nombre,
            String correo,
            OperacionCallback callback) {

        executor.execute(() -> {
            try {

                if (nombre == null || nombre.trim().isEmpty()
                        || correo == null || correo.trim().isEmpty()) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    "Completa todos los campos."
                            )
                    );
                    return;
                }

                String correoNormalizado = correo
                        .trim()
                        .toLowerCase(Locale.ROOT);

                UsuarioEntity existente =
                        usuarioDao.obtenerPorCorreo(correoNormalizado);

                if (existente != null && existente.getId() != id) {

                    mainHandler.post(() ->
                            callback.onResultado(
                                    false,
                                    "El correo pertenece a otro usuario."
                            )
                    );
                    return;
                }

                int resultado = usuarioDao.actualizar(
                        id,
                        nombre.trim(),
                        correoNormalizado
                );

                mainHandler.post(() ->
                        callback.onResultado(
                                resultado > 0,
                                resultado > 0
                                        ? "Usuario actualizado correctamente."
                                        : "No se encontró el usuario."
                        )
                );

            } catch (Exception e) {

                Log.e(TAG, "Error actualizando usuario.", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "No se pudo actualizar el usuario."
                        )
                );
            }
        });
    }

    public void eliminar(int id, OperacionCallback callback) {

        executor.execute(() -> {
            try {

                int resultado = usuarioDao.eliminar(id);

                mainHandler.post(() ->
                        callback.onResultado(
                                resultado > 0,
                                resultado > 0
                                        ? "Usuario eliminado correctamente."
                                        : "No se encontró el usuario."
                        )
                );

            } catch (Exception e) {

                Log.e(TAG, "Error eliminando usuario.", e);

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "No se pudo eliminar el usuario."
                        )
                );
            }
        });
    }

    public void cerrar() {
        executor.shutdown();
    }
}

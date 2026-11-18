package com.example.lenguasmart.repository;

import android.os.Handler;
import android.os.Looper;
import com.example.lenguasmart.database.UsuarioDao;
import com.example.lenguasmart.database.UsuarioEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class UsuarioRepository {

    public interface RegistroCallback {
        void onResultado(boolean exitoso, String mensaje);
    }
    private final UsuarioDao usuarioDao;
    private final ExecutorService executor;
    private final Handler mainHandler;

    public UsuarioRepository(UsuarioDao usuarioDao) {
        this.usuarioDao = usuarioDao;
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }
    public void registrarUsuario(
            String nombre,
            String correo,
            RegistroCallback callback) {

        executor.execute(() -> {

            UsuarioEntity existente =
                    usuarioDao.obtenerPorCorreo(correo);

            if (existente != null) {
                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Este correo ya está registrado"
                        )
                );
                return;
            }

            UsuarioEntity usuario =
                    new UsuarioEntity(nombre, correo);

            usuarioDao.insertar(usuario);

            mainHandler.post(() ->
                    callback.onResultado(
                            true,
                            "Usuario registrado correctamente"
                    )
            );
        });
    }
}

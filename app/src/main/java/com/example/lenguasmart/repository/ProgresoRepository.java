package com.example.lenguasmart.repository;

import android.os.Handler;
import android.os.Looper;

import com.example.lenguasmart.database.ProgresoDao;
import com.example.lenguasmart.database.ProgresoEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProgresoRepository {

    private final ProgresoDao progresoDao;
    private final ExecutorService executor;
    private final Handler mainHandler;

    public ProgresoRepository(ProgresoDao progresoDao) {

        this.progresoDao = progresoDao;
        this.executor = Executors.newSingleThreadExecutor();
        this.mainHandler = new Handler(Looper.getMainLooper());
    }
    public void guardar(
            ProgresoEntity progreso,
            OperacionCallback callback) {

        executor.execute(() -> {

            try {

                progresoDao.insertar(progreso);

                mainHandler.post(() ->
                        callback.onResultado(
                                true,
                                "Progreso guardado correctamente"
                        )
                );

            } catch (Exception e) {

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Error al guardar el progreso"
                        )
                );
            }
        });
    }
    public void obtenerPorUsuario(
            int usuarioId,
            ConsultaCallback callback) {

        executor.execute(() -> {

            try {

                List<ProgresoEntity> lista =
                        progresoDao.obtenerPorUsuario(usuarioId);

                mainHandler.post(() ->
                        callback.onResultado(lista)
                );

            } catch (Exception e) {

                mainHandler.post(() ->
                        callback.onResultado(null)
                );
            }
        });
    }
    public void actualizar(
            ProgresoEntity progreso,
            OperacionCallback callback) {

        executor.execute(() -> {

            try {

                progresoDao.actualizar(progreso);

                mainHandler.post(() ->
                        callback.onResultado(
                                true,
                                "Progreso actualizado correctamente"
                        )
                );

            } catch (Exception e) {

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Error al actualizar el progreso"
                        )
                );
            }
        });
    }
    public void eliminar(
            ProgresoEntity progreso,
            OperacionCallback callback) {

        executor.execute(() -> {

            try {

                progresoDao.eliminar(progreso);

                mainHandler.post(() ->
                        callback.onResultado(
                                true,
                                "Progreso eliminado correctamente"
                        )
                );

            } catch (Exception e) {

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Error al eliminar el progreso"
                        )
                );
            }
        });
    }
    public void eliminarPorUsuario(
            int usuarioId,
            OperacionCallback callback) {

        executor.execute(() -> {

            try {

                progresoDao.eliminarPorUsuario(usuarioId);

                mainHandler.post(() ->
                        callback.onResultado(
                                true,
                                "Historial eliminado correctamente"
                        )
                );

            } catch (Exception e) {

                mainHandler.post(() ->
                        callback.onResultado(
                                false,
                                "Error al eliminar el historial"
                        )
                );
            }
        });
    }
    public interface OperacionCallback {
        void onResultado(boolean exitoso, String mensaje);
    }
    public interface ConsultaCallback {
        void onResultado(List<ProgresoEntity> lista);
    }
    public void cerrar() {
        executor.shutdown();
    }
}

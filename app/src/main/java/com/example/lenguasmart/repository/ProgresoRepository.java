package com.example.lenguasmart.repository;

import android.os.Handler;
import android.os.Looper;

import com.example.lenguasmart.database.ProgresoDao;
import com.example.lenguasmart.database.ProgresoEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProgresoRepository {

    public interface OperacionCallback {
        void completar(boolean exitoso, String mensaje);
    }

    public interface ConsultaCallback {
        void completar(List<ProgresoEntity> registros);
    }

    private final ProgresoDao progresoDao;
    private final ExecutorService executor;
    private final Handler handler;

    public ProgresoRepository(ProgresoDao progresoDao) {
        this.progresoDao = progresoDao;
        this.executor = Executors.newSingleThreadExecutor();
        this.handler = new Handler(Looper.getMainLooper());
    }

    public void guardar(ProgresoEntity progreso, OperacionCallback callback) {
        executor.execute(() -> {
            try {
                long id = progresoDao.insertar(progreso);

                handler.post(() ->
                        callback.completar(
                                id > 0,
                                id > 0 ? "Progreso guardado correctamente" : "No se pudo guardar"
                        )
                );

            } catch (Exception e) {
                handler.post(() ->
                        callback.completar(false, "Error al guardar el progreso")
                );
            }
        });
    }

    public void obtenerPorUsuario(int usuarioId, ConsultaCallback callback) {
        executor.execute(() -> {
            try {
                List<ProgresoEntity> registros =
                        progresoDao.obtenerPorUsuario(usuarioId);

                handler.post(() -> callback.completar(registros));

            } catch (Exception e) {
                handler.post(() -> callback.completar(null));
            }
        });
    }

    public void actualizar(
            int id,
            int usuarioId,
            String unidad,
            String dificultad,
            boolean repetir,
            OperacionCallback callback
    ) {
        executor.execute(() -> {
            try {
                int resultado = progresoDao.actualizar(
                        id,
                        usuarioId,
                        unidad,
                        dificultad,
                        repetir
                );

                handler.post(() ->
                        callback.completar(
                                resultado > 0,
                                resultado > 0
                                        ? "Progreso actualizado correctamente"
                                        : "No se encontró el progreso"
                        )
                );

            } catch (Exception e) {
                handler.post(() ->
                        callback.completar(false, "Error al actualizar el progreso")
                );
            }
        });
    }

    public void eliminar(
            int id,
            int usuarioId,
            OperacionCallback callback
    ) {
        executor.execute(() -> {
            try {
                int resultado = progresoDao.eliminar(id, usuarioId);

                handler.post(() ->
                        callback.completar(
                                resultado > 0,
                                resultado > 0
                                        ? "Progreso eliminado correctamente"
                                        : "No se encontró el progreso"
                        )
                );

            } catch (Exception e) {
                handler.post(() ->
                        callback.completar(false, "Error al eliminar el progreso")
                );
            }
        });
    }

    public void cerrar() {
        executor.shutdown();
    }
}


package com.example.lenguasmart.repository;

import com.example.lenguasmart.database.LenguaSmartDatabase;
import com.example.lenguasmart.database.ProgresoDao;
import com.example.lenguasmart.database.ProgresoEntity;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProgresoRepository {

    private final ProgresoDao progresoDao;
    private final ExecutorService executorService;

    public ProgresoRepository(LenguaSmartDatabase database) {
        progresoDao = database.progresoDao();
        executorService = Executors.newSingleThreadExecutor();
    }

    public void guardar(ProgresoEntity progreso) {
        executorService.execute(() -> {
            ProgresoEntity existente = progresoDao.obtenerPorUnidad(
                    progreso.getUsuarioId(),
                    progreso.getUnidadId()
            );

            if (existente == null) {
                progresoDao.insertar(progreso);
            } else {
                progreso.setId(existente.getId());
                progresoDao.actualizar(progreso);
            }
        });
    }

    public void actualizar(ProgresoEntity progreso) {
        executorService.execute(() ->
                progresoDao.actualizar(progreso)
        );
    }

    public void eliminar(ProgresoEntity progreso) {
        executorService.execute(() ->
                progresoDao.eliminar(progreso)
        );
    }

    public void obtenerPorUsuario(
            int usuarioId,
            ProgresoCallback callback) {

        executorService.execute(() -> {
            List<ProgresoEntity> lista =
                    progresoDao.obtenerPorUsuario(usuarioId);

            callback.onResultado(lista);
        });
    }

    public interface ProgresoCallback {
        void onResultado(List<ProgresoEntity> lista);
    }

    public void cerrar() {
        executorService.shutdown();
    }
}

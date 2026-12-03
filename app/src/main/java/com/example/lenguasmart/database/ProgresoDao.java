package com.example.lenguasmart.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ProgresoDao {

    @Insert
    long insertar(ProgresoEntity progreso);

    @Query("SELECT * FROM progresos WHERE usuarioId = :usuarioId ORDER BY id DESC")
    List<ProgresoEntity> obtenerPorUsuario(int usuarioId);

    @Query("SELECT * FROM progresos WHERE id = :id AND usuarioId = :usuarioId LIMIT 1")
    ProgresoEntity obtenerPorId(int id, int usuarioId);

    @Query("UPDATE progresos SET unidad = :unidad, dificultad = :dificultad, necesitaRepetir = :repetir WHERE id = :id AND usuarioId = :usuarioId")
    int actualizar(int id, int usuarioId, String unidad, String dificultad, boolean repetir);

    @Query("DELETE FROM progresos WHERE id = :id AND usuarioId = :usuarioId")
    int eliminar(int id, int usuarioId);
}

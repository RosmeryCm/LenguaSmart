package com.example.lenguasmart.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ProgresoDao {

    @Insert
    long insertar(ProgresoEntity progreso);

    @Query("SELECT * FROM progresos ORDER BY id DESC")
    List<ProgresoEntity> obtenerTodos();

    @Query("SELECT * FROM progresos WHERE id = :id LIMIT 1")
    ProgresoEntity obtenerPorId(int id);

    @Query("UPDATE progresos SET unidad = :unidad, dificultad = :dificultad, necesitaRepetir = :repetir WHERE id = :id")
    int actualizar(
            int id,
            String unidad,
            String dificultad,
            boolean repetir
    );

    @Query("DELETE FROM progresos WHERE id = :id")
    int eliminar(int id);
}

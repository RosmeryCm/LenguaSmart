package com.example.lenguasmart.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ProgresoDao {

    @Insert
    void insertar(ProgresoEntity progreso);

    @Update
    void actualizar(ProgresoEntity progreso);

    @Delete
    void eliminar(ProgresoEntity progreso);

    @Query("SELECT * FROM progresos WHERE usuarioId = :usuarioId ORDER BY id DESC")
    List<ProgresoEntity> obtenerPorUsuario(int usuarioId);

    @Query("SELECT * FROM progresos WHERE id = :id")
    ProgresoEntity obtenerPorId(int id);

    @Query("SELECT COUNT(*) FROM progresos WHERE usuarioId = :usuarioId")
    int contarProgresos(int usuarioId);

    @Query("DELETE FROM progresos WHERE usuarioId = :usuarioId")
    void eliminarPorUsuario(int usuarioId);
}

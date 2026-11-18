package com.example.lenguasmart.database;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;
@Dao
public interface UsuarioDao {

    @Insert
    void insertar(UsuarioEntity usuario);

    @Query("SELECT * FROM usuarios ORDER BY id DESC")
    List<UsuarioEntity> obtenerTodos();

    @Query("SELECT * FROM usuarios WHERE id = :id")
    UsuarioEntity obtenerPorId(int id);

    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    UsuarioEntity obtenerPorCorreo(String correo);

    @Update
    void actualizar(UsuarioEntity usuario);

    @Delete
    void eliminar(UsuarioEntity usuario);

    @Query("DELETE FROM usuarios")
    void eliminarTodos();
}

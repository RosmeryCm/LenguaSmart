package com.example.lenguasmart.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface UsuarioDao {

    @Insert
    long insertar(UsuarioEntity usuario);

    @Query("SELECT * FROM usuarios ORDER BY id DESC")
    List<UsuarioEntity> obtenerTodos();

    @Query("SELECT * FROM usuarios WHERE id = :id LIMIT 1")
    UsuarioEntity obtenerPorId(int id);

    @Query("SELECT * FROM usuarios WHERE correo = :correo LIMIT 1")
    UsuarioEntity obtenerPorCorreo(String correo);

    @Query("SELECT COUNT(*) FROM usuarios")
    int contarUsuarios();

    @Query("UPDATE usuarios SET nombre = :nombre, correo = :correo WHERE id = :id")
    int actualizar(int id, String nombre, String correo);

    @Query("DELETE FROM usuarios WHERE id = :id")
    int eliminar(int id);
}

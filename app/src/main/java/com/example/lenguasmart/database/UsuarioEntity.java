package com.example.lenguasmart.database;

import androidx.room.Entity;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "usuarios",
        indices = {
                @Index(value = {"correo"}, unique = true)
        }
)
public class UsuarioEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private String nombre;
    private String correo;

    public UsuarioEntity(String nombre, String correo) {
        this.nombre = nombre;
        this.correo = correo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCorreo() {
        return correo;
    }
}

package com.example.lenguasmart.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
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

    @ColumnInfo(name = "nombre")
    private String nombre;

    @ColumnInfo(name = "correo")
    private String correo;

    @ColumnInfo(name = "passwordHash", defaultValue = "''")
    private String contrasenaHash;

    @ColumnInfo(name = "passwordSalt", defaultValue = "''")
    private String contrasenaSalt;

    public UsuarioEntity(
            String nombre,
            String correo,
            String contrasenaHash,
            String contrasenaSalt
    ) {
        this.nombre = nombre;
        this.correo = correo;
        this.contrasenaHash = contrasenaHash;
        this.contrasenaSalt = contrasenaSalt;
    }

    @Ignore
    public UsuarioEntity(String nombre, String correo) {
        this(nombre, correo, "", "");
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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = contrasenaHash;
    }

    public String getContrasenaSalt() {
        return contrasenaSalt;
    }

    public void setContrasenaSalt(String contrasenaSalt) {
        this.contrasenaSalt = contrasenaSalt;
    }
}
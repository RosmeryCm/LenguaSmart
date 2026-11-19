package com.example.lenguasmart.database;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "progresos")
public class ProgresoEntity {

    @PrimaryKey(autoGenerate = true)
    private int id;

    private int usuarioId;
    private String unidad;
    private String dificultad;
    private boolean necesitaRepetir;
    private String fecha;

    public ProgresoEntity(
            int usuarioId,
            String unidad,
            String dificultad,
            boolean necesitaRepetir,
            String fecha) {

        this.usuarioId = usuarioId;
        this.unidad = unidad;
        this.dificultad = dificultad;
        this.necesitaRepetir = necesitaRepetir;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public String getUnidad() {
        return unidad;
    }

    public String getDificultad() {
        return dificultad;
    }

    public boolean isNecesitaRepetir() {
        return necesitaRepetir;
    }

    public String getFecha() {
        return fecha;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public void setNecesitaRepetir(boolean necesitaRepetir) {
        this.necesitaRepetir = necesitaRepetir;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}

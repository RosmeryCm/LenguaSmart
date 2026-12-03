package com.example.lenguasmart.database;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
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


    @ColumnInfo(defaultValue = "0")
    private int puntuacion;

    @ColumnInfo(defaultValue = "0")
    private int totalPreguntas;

    public ProgresoEntity(
            int usuarioId,
            String unidad,
            String dificultad,
            boolean necesitaRepetir,
            String fecha,
            int puntuacion,
            int totalPreguntas) {

        this.usuarioId = usuarioId;
        this.unidad = unidad;
        this.dificultad = dificultad;
        this.necesitaRepetir = necesitaRepetir;
        this.fecha = fecha;
        this.puntuacion = puntuacion;
        this.totalPreguntas = totalPreguntas;
    }

    @Ignore
    public ProgresoEntity(
            int usuarioId,
            String unidad,
            String dificultad,
            boolean necesitaRepetir,
            String fecha) {

        this(
                usuarioId,
                unidad,
                dificultad,
                necesitaRepetir,
                fecha,
                0,
                0
        );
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

    public int getPuntuacion() {
        return puntuacion;
    }

    public int getTotalPreguntas() {
        return totalPreguntas;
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

    public void setPuntuacion(int puntuacion) {
        this.puntuacion = puntuacion;
    }

    public void setTotalPreguntas(int totalPreguntas) {
        this.totalPreguntas = totalPreguntas;
    }
}

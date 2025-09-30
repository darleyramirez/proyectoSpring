package com.example.Apiuno.models;

public class Jugador {
    Integer id;

    public Jugador(Integer id, Integer horasJugadas, String clafificacion, String descripcion, String fotografiaDePerfil) {
        this.id = id;
        this.horasJugadas = horasJugadas;
        this.clafificacion = clafificacion;
        this.descripcion = descripcion;
        this.fotografiaDePerfil = fotografiaDePerfil;
    }

    Integer horasJugadas;
    String clafificacion;
    String descripcion;

    public Jugador() {
    }
    public Integer getId() {
        return id;
    }

    public Integer getHorasJugadas() {
        return horasJugadas;
    }

    public String getClafificacion() {
        return clafificacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getFotografiaDePerfil() {
        return fotografiaDePerfil;
    }
    public void setId(Integer id) {
        this.id = id;
    }

    public void setHorasJugadas(Integer horasJugadas) {
        this.horasJugadas = horasJugadas;
    }

    public void setClafificacion(String clafificacion) {
        this.clafificacion = clafificacion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFotografiaDePerfil(String fotografiaDePerfil) {
        this.fotografiaDePerfil = fotografiaDePerfil;
    }

    String fotografiaDePerfil;
}

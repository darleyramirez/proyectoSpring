package com.example.Apiuno.models;

public class Administrador {


    public Administrador() {
    }
    Integer id;
    String coordinador;
    Integer tiempoExperiencia;
    String especialidad;

    public Administrador(Integer id, String coordinador, Integer tiempoExperiencia, String especialidad) {
        this.id = id;
        this.coordinador = coordinador;
        this.tiempoExperiencia = tiempoExperiencia;
        this.especialidad = especialidad;
    }

    public Integer getId() {
        return id;
    }

    public String getCoordinador() {
        return coordinador;
    }

    public Integer getTiempoExperiencia() {
        return tiempoExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setCoordinador(String coordinador) {
        this.coordinador = coordinador;
    }

    public void setTiempoExperiencia(Integer tiempoExperiencia) {
        this.tiempoExperiencia = tiempoExperiencia;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
}

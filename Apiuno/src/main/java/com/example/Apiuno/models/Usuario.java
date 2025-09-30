package com.example.Apiuno.models;

import java.time.LocalDate;

public class Usuario {
    private Integer id;
    private LocalDate birthdate;
    private String email;
    private String password;
    private String country;
    private String region;

    public Usuario(String name, Integer id, LocalDate birthdate, String email, String password, String country, String region) {
        this.name = name;
        this.id = id;
        this.birthdate = birthdate;
        this.email = email;
        this.password = password;
        this.country = country;
        this.region = region;
    }
    public Usuario() {
    }

    private String name;

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthdate() {
        return birthdate;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getCountry() {
        return country;
    }

    public String getRegion() {
        return region;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBirthdate(LocalDate birthdate) {
        this.birthdate = birthdate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}


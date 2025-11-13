package com.cleansuite.model;

public class User {

    private String nombreCompleto;
    private String documento;
    private String password;
    private String rol; // "ADMIN" o "COLABORADOR"

    // Constructor por defecto: cualquier registro nuevo será COLABORADOR
    public User(String nombreCompleto, String documento, String password) {
        this(nombreCompleto, documento, password, "COLABORADOR");
    }

    public User(String nombreCompleto, String documento, String password, String rol) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.password = password;
        this.rol = rol;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}

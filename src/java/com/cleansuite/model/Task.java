package com.cleansuite.model;

public class Task {

    private int id;
    private String responsableDocumento;
    private String responsableNombre;
    private int numeroHabitacion;
    private String estado; // PENDIENTE, EN_CURSO, FINALIZADO, NO_MOLESTAR, NO_REQUIERE_SERVICIO
    private boolean checkOut;
    private boolean servicio;
    private boolean servicioCompleto;
    private String observaciones;
    private boolean tomada; // true cuando ya la gestionaron al menos una vez

    public Task(int id, String responsableDocumento, String responsableNombre,
                int numeroHabitacion, String estado) {
        this.id = id;
        this.responsableDocumento = responsableDocumento;
        this.responsableNombre = responsableNombre;
        this.numeroHabitacion = numeroHabitacion;
        this.estado = estado;
        this.checkOut = false;
        this.servicio = false;
        this.servicioCompleto = false;
        this.observaciones = "";
        this.tomada = false;
    }

    public int getId() {
        return id;
    }

    public String getResponsableDocumento() {
        return responsableDocumento;
    }

    public void setResponsableDocumento(String responsableDocumento) {
        this.responsableDocumento = responsableDocumento;
    }

    public String getResponsableNombre() {
        return responsableNombre;
    }

    public void setResponsableNombre(String responsableNombre) {
        this.responsableNombre = responsableNombre;
    }

    public int getNumeroHabitacion() {
        return numeroHabitacion;
    }

    public void setNumeroHabitacion(int numeroHabitacion) {
        this.numeroHabitacion = numeroHabitacion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public boolean isCheckOut() {
        return checkOut;
    }

    public void setCheckOut(boolean checkOut) {
        this.checkOut = checkOut;
    }

    public boolean isServicio() {
        return servicio;
    }

    public void setServicio(boolean servicio) {
        this.servicio = servicio;
    }

    public boolean isServicioCompleto() {
        return servicioCompleto;
    }

    public void setServicioCompleto(boolean servicioCompleto) {
        this.servicioCompleto = servicioCompleto;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public boolean isTomada() {
        return tomada;
    }

    public void setTomada(boolean tomada) {
        this.tomada = tomada;
    }
}

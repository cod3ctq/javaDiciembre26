package com.mycompany.app;

public class ReproductorUSBmp3 extends MemoriaUSB {
    String tipoBateria;
    String controles;
    String pantalla;
    String salida;
public ReproductorUSBmp3() {
        super(0, null, 0, 0, 0);
    }

    public ReproductorUSBmp3(double capacidad, String marca, double utilizado, int versionUSB, int velocidadLectura,
                             String tipoBateria, String controles, String pantalla, String salida) {
        super(capacidad, marca, utilizado, versionUSB, velocidadLectura);
        this.tipoBateria = tipoBateria;
        this.controles = controles;
        this.pantalla = pantalla;
        this.salida = salida;
    }

    // Getters and Setters
    public String getTipoBateria() {
        return tipoBateria;
    }

    public void setTipoBateria(String tipoBateria) {
        this.tipoBateria = tipoBateria;
    }

    public String getControles() {
        return controles;
    }

    public void setControles(String controles) {
        this.controles = controles;
    }

    public String getPantalla() {
        return pantalla;
    }

    public void setPantalla(String pantalla) {
        this.pantalla = pantalla;
    }

    public String getSalida() {
        return salida;
    }

    public void setSalida(String salida) {
        this.salida = salida;
    }    
}

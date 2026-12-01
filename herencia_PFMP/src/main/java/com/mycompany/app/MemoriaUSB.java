package com.mycompany.app;

public class MemoriaUSB {
    double capacidad;
    String marca;
    double utilizado;
    int versionUSB;
    int velocidadLectura;

    public MemoriaUSB() {
    }

    public MemoriaUSB(double capacidad, String marca, double utilizado, int versionUSB, int velocidadLectura) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.utilizado = utilizado;
        this.versionUSB = versionUSB;
        this.velocidadLectura = velocidadLectura;
    }

    // Getters and Setters
    public double getCapacidad() {
        return capacidad;
}

    public String getMarca() {
        return marca;
    }

    public double getUtilizado() {
        return utilizado;
    }

    public int getVersionUSB() {
        return versionUSB;
    }

    public int getVelocidadLectura() {
        return velocidadLectura;
    }

    public void setCapacidad(double capacidad) {
        this.capacidad = capacidad;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setUtilizado(double utilizado) {
        this.utilizado = utilizado;
    }

    public void setVersionUSB(int versionUSB) {
        this.versionUSB = versionUSB;
    }

    public void setVelocidadLectura(int velocidadLectura) {
        this.velocidadLectura = velocidadLectura;
    }

    @Override
    public String toString() {
        return "MemoriaUSB{" +
                "capacidad=" + capacidad +
                ", marca='" + marca + '\'' +
                ", utilizado=" + utilizado +
                ", versionUSB=" + versionUSB +
                ", velocidadLectura=" + velocidadLectura +
                '}';
    }
}
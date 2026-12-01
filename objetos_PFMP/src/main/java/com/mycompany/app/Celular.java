package com.mycompany.app;

public class Celular {
    String marca;
    String modelo;
    double precio;
    String imei;

    public Celular(String marca, String modelo, double precio, String imei) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.imei = imei;
    }

    // Getters and Setters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getImei() {
        return imei;
    }

    public double getPrecio() {
        return precio;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    @Override 
    public String toString() {
        return "Celular{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                ", imei='" + imei + '\'' +
                '}';
    }

    public void llamar(String numero) {
        System.out.println("Llamando al número: " + numero);
    }

    public void enviarMensaje(String numero, String mensaje) {
        System.out.println("Enviando mensaje a " + numero + ": " + mensaje);
    }
}

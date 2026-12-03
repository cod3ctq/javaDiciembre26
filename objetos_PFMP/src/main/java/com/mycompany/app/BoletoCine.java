package com.mycompany.app;

public class BoletoCine extends Boleto {
    String pelicula;
    int asiento;

    public BoletoCine(int numBoleto, double precio, String pelicula, int asiento) {
        super(numBoleto, precio);
        this.pelicula = pelicula;
        this.asiento = asiento;
    }

    // Getters and Setters
    public String getPelicula() {
        return pelicula;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public void setAsiento(int asiento) {
        this.asiento = asiento;
    }
    
    @Override 
    public String toString() {
        return "BoletoCine{" +
                "numBoleto=" + numBoleto +
                ", precio=" + precio +
                ", pelicula='" + pelicula + '\'' +
                ", asiento=" + asiento +
                '}';
    }
}

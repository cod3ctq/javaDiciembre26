package com.mycompany.app;

public class BoletoAvion extends Boleto {
    String destino;
    int numVuelo;
    int Asiento;

    public BoletoAvion(int numBoleto, double precio, String destino, int numVuelo, int Asiento) {
        super(numBoleto, precio);
        this.destino = destino;
        this.numVuelo = numVuelo;
        this.Asiento = Asiento;
    }

    // Getters and Setters

    public String getDestino() {
        return destino;
    }

    public int getNumVuelo() {
        return numVuelo;
    }

    public int getAsiento() {
        return Asiento;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public void setNumVuelo(int numVuelo) {
        this.numVuelo = numVuelo;
    }

    public void setAsiento(int Asiento) {
        this.Asiento = Asiento;
    }
    
    @Override 
    public String toString() {
        return "BoletoAvion{" +
                "numBoleto=" + numBoleto +
                ", precio=" + precio +
                ", destino='" + destino + '\'' +
                ", numVuelo=" + numVuelo +
                ", Asiento=" + Asiento +
                '}';
    }
}

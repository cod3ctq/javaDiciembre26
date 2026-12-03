package com.mycompany.paquete1;

public class ClaseOriginal {
    public String primerValor;
    protected double segundoValor;
    private int tercerValor;

    public ClaseOriginal(String primerValor, double segundoValor, int tercerValor) {
        this.primerValor = primerValor;
        this.segundoValor = segundoValor;
        this.tercerValor = tercerValor;
    }

    // Getters and Setters
    public String getPrimerValor() {
        return primerValor;
    }

    public void setPrimerValor(String primerValor) {
        this.primerValor = primerValor;
    }

    public double getSegundoValor() {
        return segundoValor;
    }

    public void setSegundoValor(double segundoValor) {
        this.segundoValor = segundoValor;
    }

    public int getTercerValor() {
        return tercerValor;
    }

    public void setTercerValor(int tercerValor) {
        this.tercerValor = tercerValor;
    }
}

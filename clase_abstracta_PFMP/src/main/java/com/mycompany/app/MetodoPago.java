package com.mycompany.app;

public abstract class MetodoPago {
    double montoPorPagar;

    MetodoPago() {
    }

    MetodoPago(double montoPorPagar) {
        this.montoPorPagar = montoPorPagar;
    }

    //Getters y Setters

    public double getMontoPorPagar() {
        return montoPorPagar;
    }

    public void setMontoPorPagar(double montoPorPagar) {
        this.montoPorPagar = montoPorPagar;
    }

    @Override 
    public String toString() {
        return "Monto por pagar: " + montoPorPagar;
    }

    public abstract void ProcesarPago(double monto);
}

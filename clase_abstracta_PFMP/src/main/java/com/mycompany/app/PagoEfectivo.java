package com.mycompany.app;

public class PagoEfectivo extends MetodoPago {

    double efectivoRecibido;

    public PagoEfectivo(double montoPorPagar, double efectivoRecibido) {
        super(montoPorPagar);
        this.efectivoRecibido = efectivoRecibido;
    }

    @Override
    public void ProcesarPago(double monto) {
        if (efectivoRecibido >= monto) {
            double cambio = efectivoRecibido - monto;
            System.out.println("Pago realizado en efectivo. Cambio: " + cambio);
        } else {
            System.out.println("Pago insuficiente. Efectivo recibido: " + efectivoRecibido);
        }
    }
    
}

package com.mycompany.app;

public class BoletoRifa extends Boleto {

    String cliente;

    public BoletoRifa(int numBoleto, double precio, String cliente) {
        super(numBoleto, precio);
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    @Override 
    public String toString() {
        return "BoletoRifa{" +
                "numBoleto=" + numBoleto +
                ", precio=" + precio +
                ", cliente='" + cliente + '\'' +
                '}';
    }
}

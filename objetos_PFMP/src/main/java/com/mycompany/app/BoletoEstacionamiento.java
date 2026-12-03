package com.mycompany.app;

public class BoletoEstacionamiento extends Boleto {

    String horaEntrada;
    String horaSalida;

    public BoletoEstacionamiento(int numBoleto, double precio, String horaEntrada, String horaSalida) {
        super(numBoleto, precio);
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
    }

    // Getters and Setters
    public String getHoraEntrada() {
        return horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }
    
    @Override 
    public String toString() {
        return "BoletoEstacionamiento{" +
                "numBoleto=" + getNumBoleto() +
                ", precio=" + getPrecio() +
                ", horaEntrada='" + horaEntrada + '\'' +
                ", horaSalida='" + horaSalida + '\'' +
                '}';
    }
}

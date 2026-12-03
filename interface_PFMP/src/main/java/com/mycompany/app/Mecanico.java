package com.mycompany.app;

public class Mecanico extends Empleado implements IMecanica {
    @Override
    public void cambiarAceite() {
        System.out.println("Cambiando el aceite del motor.");
    }

    @Override
    public void soldar() {
        System.out.println("Solderando piezas metálicas.");
    }

    @Override
    public void leerScanner() {
        System.out.println("Leyendo código de barras con el escáner.");
    }

    @Override
    public Void manejar() {
        System.out.println("Manejando el vehículo para inspección.");
        return null;
    }

    // getters y setters para los atributos heredados de Empleado
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(String fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getNss() {
        return nss;
    }

    public void setNss(String nss) {
        this.nss = nss;
    }
}

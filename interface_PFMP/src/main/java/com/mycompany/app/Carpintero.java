package com.mycompany.app;

public class Carpintero extends Empleado implements ICarpinteria {
    @Override
    public void prepararMadera() {
        System.out.println("Preparando la madera para la carpintería.");
    }

    @Override
    public void lijar() {
        System.out.println("Lijando la madera para un acabado suave.");
    }

    @Override
    public void pulir() {
        System.out.println("Puliendo la madera para un acabado brillante.");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la madera según las medidas requeridas.");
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

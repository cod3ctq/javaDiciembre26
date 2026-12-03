package com.mycompany.app;

public class Albanil extends Empleado implements IConstruccion {
    @Override
    public void prepararColado() {
        System.out.println("Preparando el colado para la construcción.");
    }

    @Override
    public void medir() {
        System.out.println("Midiendo las dimensiones para la construcción.");
    }

    @Override
    public void contruirMuro() {
        System.out.println("Construyendo el muro.");
    }

    @Override
    public void crearCastillos() {
        System.out.println("Creando castillos para la construcción.");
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

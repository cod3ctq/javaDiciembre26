package com.mycompany.app;

//esta clase esta usando varias interfaces

public class AyudanteGeneral extends Empleado implements ICarpinteria, IMecanica, IConstruccion {
    @Override
    public void prepararMadera() {
        System.out.println("Preparando la madera");
    }

    @Override
    public void lijar() {
        System.out.println("Lijando la madera");
    }

    @Override
    public void pulir() {
        System.out.println("Puliendo la madera");
    }

    @Override
    public void cortar() {
        System.out.println("Cortando la madera");
    }

    @Override
    public void cambiarAceite() {
        System.out.println("Cambiando el aceite del auto");
    }

    @Override
    public void soldar() {
        System.out.println("Soldando piezas de metal");
    }

    @Override
    public void leerScanner() {
        System.out.println("Leyendo el scanner del auto");
    }

    @Override
    public Void manejar() {
        System.out.println("Manejando el auto");
        return null;
    }

    @Override
    public void prepararColado() {
        System.out.println("Preparando el colado de cemento");
    }

    @Override
    public void medir() {
        System.out.println("Midiendo el terreno para la construcción");
    }

    @Override
    public void contruirMuro() {
        System.out.println("Construyendo un muro de ladrillos");
    }

    @Override
    public void crearCastillos() {
        System.out.println("Creando castillos de arena en la playa");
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

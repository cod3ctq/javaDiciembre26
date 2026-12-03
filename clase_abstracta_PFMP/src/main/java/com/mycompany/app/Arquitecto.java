package com.mycompany.app;

public class Arquitecto extends Profesionista {
    
    public Arquitecto(String nombre, String fechaNacimiento, String profesion, String cedula) {
        super(nombre, fechaNacimiento, profesion, cedula);
    }

    @Override
    public void trabajar() {
        System.out.println("El arquitecto está trabajando.");
    }
}

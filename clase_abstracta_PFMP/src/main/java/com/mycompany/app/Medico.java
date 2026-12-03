package com.mycompany.app;

public class Medico extends Profesionista {

    public Medico(String nombre, String fechaNacimiento, String profesion, String cedula) {
        super(nombre, fechaNacimiento, profesion, cedula);
    }

    @Override
    public void trabajar() {
        System.out.println("El médico está trabajando.");
    }
}

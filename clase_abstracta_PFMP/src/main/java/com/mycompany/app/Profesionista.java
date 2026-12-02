package com.mycompany.app;


public abstract class Profesionista {

    String nombre;
    String fechaNacimiento;
    String profesion;
    String cedula;

    //Getters y Setters

    public Profesionista(String nombre2, String fechaNacimiento2, String profesion2, String cedula2) {
        this.nombre = nombre2;
        this.fechaNacimiento = fechaNacimiento2;
        this.profesion = profesion2;
        this.cedula = cedula2;
    }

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

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String toString() {
        return "Nombre: " + nombre + "\nFecha de Nacimiento: " + fechaNacimiento + "\nProfesion: " + profesion + "\nCedula: " + cedula;
    }

    public abstract void trabajar();
}

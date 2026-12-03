package com.mycompany.app;

public abstract class Personaje {

    String nombre;
    int vida;
    int energia;

    public Personaje(String nombre, int vida, int energia) {
        this.nombre = nombre;
        this.vida = vida;
        this.energia = energia;
    }

    public String getNombre() {
        return nombre;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void recibirDanio(int danio) {
        vida = Math.max(0, vida - danio);

        System.out.println(nombre + " recibe " + danio + " de daño.");

        if (!estaVivo()) {
            System.out.println(nombre + " ha sido derrotado.");
        }
    }

    public boolean consumirEnergia(int cantidad) {
        if (energia < cantidad) {
            System.out.println("Energía insuficiente.");
            return false;
        }

        energia -= cantidad;
        return true;
    }

    public void mostrarEstado() {
        System.out.println(
            nombre + " | Vida: " + vida +
            " | Energía: " + energia
        );
    }

    public abstract void atacar(Personaje objetivo);

    public abstract void habilidadEspecial(Personaje objetivo);
}
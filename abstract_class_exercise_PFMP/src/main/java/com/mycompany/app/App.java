package com.mycompany.app;

public class App {
    public static void main(String[] args) {

        Personaje guerrero = new Guerrero("Dustin", 21, 32);
        Personaje mago = new Mago("Nathaniel", 1000, 20);
        Personaje arquero = new Arquero("Kaelan", 18, 25);

        guerrero.atacar(mago);
        mago.habilidadEspecial(guerrero);
        arquero.atacar(guerrero);

        guerrero.mostrarEstado();
        mago.mostrarEstado();
        arquero.mostrarEstado();
    }
}
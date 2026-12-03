package com.mycompany.app;

public class Mago extends Personaje {

    public Mago(String nombre, int vida, int energia) {
        super(nombre, vida, energia);
    }

    @Override
    public void atacar(Personaje objetivo) {
        if (consumirEnergia(5)) {
            int danio = 10;
            System.out.println(nombre + " lanza un hechizo a " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }

    @Override
    public void habilidadEspecial(Personaje objetivo) {
        if (consumirEnergia(20)) {
            int danio = 30;
            System.out.println(nombre + " usa su habilidad especial mágica contra " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }
    
}

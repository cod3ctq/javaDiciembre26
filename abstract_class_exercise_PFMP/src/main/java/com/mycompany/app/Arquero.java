package com.mycompany.app;

public class Arquero extends Personaje {

    public Arquero(String nombre, int vida, int energia) {
        super(nombre, vida, energia);
    }

    @Override
    public void atacar(Personaje objetivo) {
        if (consumirEnergia(7)) {
            int danio = 12;
            System.out.println(nombre + " dispara una flecha a " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }

    @Override
    public void habilidadEspecial(Personaje objetivo) {
        if (consumirEnergia(25)) {
            int danio = 35;
            System.out.println(nombre + " usa su habilidad especial de arquero contra " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }
    
}

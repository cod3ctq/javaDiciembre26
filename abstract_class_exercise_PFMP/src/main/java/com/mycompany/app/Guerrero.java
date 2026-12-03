package com.mycompany.app;

public class Guerrero extends Personaje {

    public Guerrero(String nombre, int vida, int energia) {
        super(nombre, vida, energia);
    }

    @Override
    public void atacar(Personaje objetivo) {
        if (consumirEnergia(10)) {
            int danio = 15;
            System.out.println(nombre + " ataca a " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }

    @Override
    public void habilidadEspecial(Personaje objetivo) {
        if (consumirEnergia(30)) {
            int danio = 40;
            System.out.println(nombre + " usa su habilidad especial contra " + objetivo.getNombre() + " causando " + danio + " de daño.");
            objetivo.recibirDanio(danio);
        }
    }
    
}

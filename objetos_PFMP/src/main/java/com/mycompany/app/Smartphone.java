package com.mycompany.app;

import java.util.Scanner;

public class Smartphone extends Celular {

    String sistemaOperativo;
    Scanner scanner;

    public Smartphone(String marca, String modelo, double precio, String imei, String sistemaOperativo) {
        super(marca, modelo, precio, imei);
        this.sistemaOperativo = sistemaOperativo;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }

    @Override
    public void llamar(String numero) {
        System.out.println("Llamar por");
        System.out.println("1. Red de operador");
        System.out.println("2. Whatsapp");
        System.out.println("3. Telegram");
        System.out.print("4. Messenger");
        System.out.print("5. Instagram");
        int opcion = scanner.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Llamando al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
                break;
            case 2:
                System.out.println("Llamando por Whatsapp al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
                break;
            case 3:
                System.out.println("Llamando por Telegram al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
                break;
            case 4:
                System.out.println("Llamando por Messenger al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
                break;
            case 5:
                System.out.println("Llamando por Instagram al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
                break;
            default:
                System.out.println("Opción inválida");
        }
    }

    @Override
    public void enviarMensaje(String numero, String mensaje) {
        System.out.println("Enviando mensaje: '" + mensaje + "' al número: " + numero + " desde un smartphone con sistema operativo: " + sistemaOperativo);
    }
}

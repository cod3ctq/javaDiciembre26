package com.mycompany.app;

public class App {
    public static void main(String[] args) {

        Car car = new Car(
            "Toyota",     // Marca
            "Corolla",    // Modelo
            2025,         // Año
            "Gasoline",   // Tipo de motor
            150,          // Caballos de fuerza
            "Manual",     // Tipo de transmisión
            6,            // Número de marchas
            "Disc",       // Tipo de frenos
            true,         // Sistema ABS
            "Electric",   // Tipo de dirección
            true          // Dirección asistida
        );

        System.out.println(car);
    }
}
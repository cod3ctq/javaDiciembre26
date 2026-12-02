package com.mycompany.app;

public class App {
    public static void main(String[] args) {

        // Successful payment example
        // PagoTarjeta pagoTarjeta = new PagoTarjeta(
        //     200.0,
        //     "8901234567123456",
        //     "6234"
        // );

        // pagoTarjeta.ProcesarPago(200.0);

        // Insufficient balance example
        PagoTarjeta pagoTarjeta = new PagoTarjeta(
            2000000.0,
            "8901234567123456",
            "6234"
        );
        pagoTarjeta.ProcesarPago(2000000.0);
    }

} 
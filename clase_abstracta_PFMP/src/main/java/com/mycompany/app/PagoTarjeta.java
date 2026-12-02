package com.mycompany.app;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

public class PagoTarjeta extends MetodoPago {

    String numeroTarjeta;
    String nip;
    File archivo;
    FileReader lectorArchivo;

    public PagoTarjeta(double montoPorPagar, String numeroTarjeta, String nip) {
        super(montoPorPagar);
        this.numeroTarjeta = numeroTarjeta;
        this.nip = nip;
    }

    @Override
    public void ProcesarPago(double monto) {
        Cuenta cuenta = BuscarCuenta(numeroTarjeta);
        if (cuenta != null) {
            if (cuenta.estado == 1) {
                if (cuenta.saldo >= monto) {
                    cuenta.saldo -= monto;
                    System.out.println("Pago realizado con tarjeta. Saldo restante: " + cuenta.saldo);
                } else {
                    System.out.println("Saldo insuficiente en la cuenta.");
                }
            } else {
                System.out.println("La cuenta está bloqueada.");
            }
        } else {
            System.out.println("Cuenta no encontrada.");
        }
        
    }

    public Cuenta BuscarCuenta(String numeroTarjeta) {
    File file = new File("/workspaces/clase_abstracta_PFMP/cuentas.txt");
    String linea;
    String[] datos;

    try (BufferedReader br = new BufferedReader(new FileReader(file))) {

        while ((linea = br.readLine()) != null) {
            datos = linea.split(",");

            Cuenta cuenta = new Cuenta();

            cuenta.numeroTarjeta = datos[0];
            cuenta.numeroCuenta = datos[1];
            cuenta.nip = Integer.parseInt(datos[2]);
            cuenta.saldo = Integer.parseInt(datos[3]);
            cuenta.estado = Integer.parseInt(datos[4]);

            if (cuenta.numeroTarjeta.equals(numeroTarjeta)
                    && cuenta.nip == Integer.parseInt(nip)) {

                System.out.println("Cuenta encontrada: " + cuenta.numeroCuenta);

                return cuenta;
            }
        }

    } catch (Exception e) {
        System.out.println("Error al leer el archivo: " + e.getMessage());
    }

    return null;
}
}

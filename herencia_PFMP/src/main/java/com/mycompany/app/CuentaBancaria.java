package com.mycompany.app;

public class CuentaBancaria {
    String nombre;
    String rfc;
    String numeroCuenta;
    double saldo;
    String Producto;

    public CuentaBancaria() {
    }
    public CuentaBancaria(String nombre, String rfc, String numeroCuenta, double saldo, String Producto) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
        this.Producto = Producto;
    }

    // Getters and Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getRfc() {
        return rfc;
    }
    public void setRfc(String rfc) {
        this.rfc = rfc;
    }
    public String getNumeroCuenta() {
        return numeroCuenta;
    }
    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    public double getSaldo() {
        return saldo;
    }
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    public String getProducto() {
        return Producto;
    }
    public void setProducto(String Producto) {
        this.Producto = Producto;
    }
    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "nombre='" + nombre + '\'' +
                ", rfc='" + rfc + '\'' +
                ", numeroCuenta='" + numeroCuenta + '\'' +
                ", saldo=" + saldo +
                ", Producto='" + Producto + '\'' +
                '}';
    }
}
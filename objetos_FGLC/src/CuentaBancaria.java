

public class CuentaBancaria {

    String nombre;
    String rfc;
    String producto; //Creduto,debito,clasica
    double saldo;
    String numeroCuenta;


    public CuentaBancaria(){}

    public CuentaBancaria(String nombre, String rfc, String producto, double saldo, String numeroCuenta) {
        this.nombre = nombre;
        this.rfc = rfc;
        this.producto = producto;
        this.saldo = saldo;
        this.numeroCuenta = numeroCuenta;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRfc() {
        return rfc;
    }

    public String getProducto() {
        return producto;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    @Override
    public String toString() {
        return "CuentaBancaria{" +
                "nombre='" + nombre + '\'' +
                ", rfc='" + rfc + '\'' +
                ", producto='" + producto + '\'' +
                ", saldo=" + saldo +
                ", numeroCuenta='" + numeroCuenta + '\'' +
                '}';
    }
}

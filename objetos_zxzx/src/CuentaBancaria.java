
public class CuentaBancaria {

    String nombre;
    String rfc;
    String producto; //credito, debito, clasica,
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

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getRfc() {
        return rfc;
    }

    public void setRfc(String rfc) {
        this.rfc = rfc;
    }

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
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

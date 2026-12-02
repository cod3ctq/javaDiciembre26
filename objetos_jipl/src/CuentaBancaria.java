public class CuentaBancaria {
    String nombre;
    String RFC;
    //int fechanacimiento;
    String producto; // credito, debito
    double saldo;
    String numeroCuenta;

    public CuentaBancaria(){

    }

    public CuentaBancaria(String nombre, String RFC, String producto, double saldo, String numeroCuenta) {
        this.nombre = nombre;
        this.RFC = RFC;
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

    public String getRFC() {
        return RFC;
    }

    public void setRFC(String RFC) {
        this.RFC = RFC;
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
                ", RFC='" + RFC + '\'' +
                ", producto='" + producto + '\'' +
                ", saldo=" + saldo +
                ", numeroCuenta='" + numeroCuenta + '\'' +
                '}';
    }
}

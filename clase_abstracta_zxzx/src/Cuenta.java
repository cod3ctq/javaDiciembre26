public class Cuenta {

    String numTarjeta;
    String numCuenta;
    String nip;
    int saldo;
    char status;


    public Cuenta(String numTarjeta, String numCuenta, String nip, int saldo, char status) {
        this.numTarjeta = numTarjeta;
        this.numCuenta = numCuenta;
        this.nip = nip;
        this.saldo = saldo;
        this.status = status;
    }


    public String getNumTarjeta() {
        return numTarjeta;
    }

    public void setNumTarjeta(String numTarjeta) {
        this.numTarjeta = numTarjeta;
    }

    public String getNumCuenta() {
        return numCuenta;
    }

    public void setNumCuenta(String numCuenta) {
        this.numCuenta = numCuenta;
    }

    public String getNip() {
        return nip;
    }

    public void setNip(String nip) {
        this.nip = nip;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        this.saldo = saldo;
    }

    public char getStatus() {
        return status;
    }

    public void setStatus(char status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Cuenta{" +
                "numTarjeta='" + numTarjeta + '\'' +
                ", numCuenta='" + numCuenta + '\'' +
                ", nip='" + nip + '\'' +
                ", saldo=" + saldo +
                ", status=" + status +
                '}';
    }
}

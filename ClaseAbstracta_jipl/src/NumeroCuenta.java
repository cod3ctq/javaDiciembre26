public class NumeroCuenta {
    String numtarjeta;
    String numcuenta;
    String nip;
    int saldo;
    char status;

    public NumeroCuenta () {

    }

    public NumeroCuenta(String numtarjeta, String numcuenta, String nip, int saldo, char status) {
        this.numtarjeta = numtarjeta;
        this.numcuenta = numcuenta;
        this.nip = nip;
        this.saldo = saldo;
        this.status = status;
    }

    public String getNumtarjeta() {
        return numtarjeta;
    }

    public void setNumtarjeta(String numtarjeta) {
        this.numtarjeta = numtarjeta;
    }

    public String getNumcuenta() {
        return numcuenta;
    }

    public void setNumcuenta(String numcuenta) {
        this.numcuenta = numcuenta;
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
        return "NumeroCuenta{" +
                "numtarjeta='" + numtarjeta + '\'' +
                ", numcuenta='" + numcuenta + '\'' +
                ", nip='" + nip + '\'' +
                ", saldo=" + saldo +
                ", status=" + status +
                '}';
    }

}

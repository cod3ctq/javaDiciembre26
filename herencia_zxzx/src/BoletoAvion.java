public class BoletoAvion extends Boleto{

    String destino;
    int numVuelo;
    int asiento;

    public BoletoAvion(){}

    public BoletoAvion(int numBoleto, double precio, int numVuelo, String destino, int asiento) {
        super(numBoleto, precio);
        this.numVuelo = numVuelo;
        this.destino = destino;
        this.asiento = asiento;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public int getNumVuelo() {
        return numVuelo;
    }

    public void setNumVuelo(int numVuelo) {
        this.numVuelo = numVuelo;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setAsiento(int asiento) {
        this.asiento = asiento;
    }

    @Override
    public String toString() {
        return "BoletoAvion{" +
                "destino='" + destino + '\'' +
                ", numVuelo=" + numVuelo +
                ", asiento=" + asiento +
                ", numBoleto=" + numBoleto +
                ", precio=" + precio +
                '}';
    }
}

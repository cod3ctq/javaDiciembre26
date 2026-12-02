public class BoletodeAvion extends Boleto{

    String destino;
    int numVuelo;
            int asiento;

            public BoletodeAvion(){}

    public BoletodeAvion(int numBoleto, double precio, String destino, int numVuelo, int asiento) {
        super(numBoleto, precio);
        this.destino = destino;
        this.numVuelo = numVuelo;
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
        return "BoletodeAvion{" +
                "destino='" + destino + '\'' +
                ", numVuelo=" + numVuelo +
                ", asiento=" + asiento +
                ", numBoleto=" + numBoleto +
                ", precio=" + precio +
                '}';
    }
}

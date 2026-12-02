public class Boletocine extends  Boleto{
    String pelicula;
    int asiento;

    public Boletocine(){}

    public Boletocine(int numBoleto, double precio, String pelicula, int asiento) {
        super(numBoleto, precio);
        this.pelicula = pelicula;
        this.asiento = asiento;
    }

    public String getPelicula() {
        return pelicula;
    }

    public void setPelicula(String pelicula) {
        this.pelicula = pelicula;
    }

    public int getAsiento() {
        return asiento;
    }

    public void setAsiento(int asiento) {
        this.asiento = asiento;
    }

    @Override
    public String toString() {
        return "Boletocine{" +
                "pelicula='" + pelicula + '\'' +
                ", asiento=" + asiento +
                ", numBoleto=" + numBoleto +
                ", precio=" + precio +
                '}';
    }
}

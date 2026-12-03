public class BoletoCine extends Boleto{

    String pelicula;
    int asiento;

    public BoletoCine(int numBoleto, double precio, String pelicula, int asiento) {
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
}

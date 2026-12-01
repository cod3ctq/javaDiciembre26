public class BoletoCine extends Boleto {
    String pelicula;
    int asiento;

  public BoletoCine (){

  }

    public BoletoCine(int boleto, double precio, String pelicula, int asiento) {
        super(boleto, precio);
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
        return "BoletoCine{" +
                "pelicula='" + pelicula + '\'' +
                ", asiento=" + asiento +
                ", Boleto=" + Boleto +
                ", precio=" + precio +
                '}';
    }
}

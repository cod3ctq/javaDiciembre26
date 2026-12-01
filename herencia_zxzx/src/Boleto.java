public class Boleto {


    Object ob;

    int numBoleto;
    double precio;


    public Boleto(){

    }


    public Boleto(int numBoleto, double precio) {
        this.numBoleto = numBoleto;
        this.precio = precio;
    }


    public int getNumBoleto() {
        return numBoleto;
    }

    public void setNumBoleto(int numBoleto) {
        this.numBoleto = numBoleto;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Boleto{" +
                "numBoleto=" + numBoleto +
                ", precio=" + precio +
                '}';
    }
}

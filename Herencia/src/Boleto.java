public class Boleto {

    int Boleto;
    double precio;
    public Boleto (){

    }

    public Boleto(int boleto, double precio) {
        Boleto = boleto;
        this.precio = precio;
    }

    public int getBoleto() {
        return Boleto;
    }

    public void setBoleto(int boleto) {
        Boleto = boleto;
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
                "Boleto=" + Boleto +
                ", precio=" + precio +
                '}';
    }
}

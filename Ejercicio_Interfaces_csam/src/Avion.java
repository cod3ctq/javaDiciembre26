public class Avion  extends Transporte implements IAereo{
    double kilometros;
    public  Avion(){}


    public double getKilometros() {
        return kilometros;
    }

    public void setKilometros(double kilometros) {
        this.kilometros = kilometros;
    }

    public Avion(String nombre, int numero_pasajeros, double kilometros) {
        super(nombre, numero_pasajeros);
        this.kilometros = kilometros;
    }

    @Override
    public String toString() {
        return "Avion{" +
                "kilometros=" + kilometros +
                ", nombre='" + nombre + '\'' +
                ", numero_pasajeros=" + numero_pasajeros +
                '}';
    }

    @Override
    public void volar() {

    }
}

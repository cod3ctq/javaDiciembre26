public class Auto extends Transporte implements ITerrestre {
  double kilometraje;

public  Auto(){}




    public Auto(String nombre, int numero_pasajeros, double kilometraje) {
        super(nombre, numero_pasajeros);
        this.kilometraje = kilometraje;
    }

    public double getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(double kilometraje) {
        this.kilometraje = kilometraje;
    }

    @Override
    public String toString() {
        return "Auto{" +
                "kilometraje=" + kilometraje +
                ", nombre='" + nombre + '\'' +
                ", numero_pasajeros=" + numero_pasajeros +
                '}';
    }

    @Override
    public void conducir() {

    }
}

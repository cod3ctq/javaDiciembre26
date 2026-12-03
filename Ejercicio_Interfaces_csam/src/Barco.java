public class Barco  extends Transporte implements IAcuatico{

    double millas;

    public Barco(){}

    public double getMillas() {
        return millas;
    }

    public void setMillas(double millas) {
        this.millas = millas;
    }


    public Barco(String nombre, int numero_pasajeros, double millas) {
        super(nombre, numero_pasajeros);
        this.millas = millas;
    }

    @Override
    public String toString() {
        return "Barco{" +
                "nombre='" + nombre + '\'' +
                ", numero_pasajeros=" + numero_pasajeros +
                '}';
    }

    @Override
    public void navegar() {

    }
}

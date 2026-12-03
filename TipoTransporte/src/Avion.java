public class Avion extends Conductor implements IAereo{


    @Override
    public void volar(double kilometros) {
        System.out.println("El piloto " + getNombre() + " está volando el avión por " + kilometros + " kilómetros.");
    }
}

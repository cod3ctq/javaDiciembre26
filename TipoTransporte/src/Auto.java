public class Auto extends Conductor implements ITerrestre{

    @Override
    public void conducir(double kilometros) {
        System.out.println("El conductor " + getNombre() + " está conduciendo el auto por " + kilometros + " kilómetros.");

    }
}

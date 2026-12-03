public class Barco extends Conductor implements IAcuatico{

    @Override
    public void navegar(double millas) {
        System.out.println("El capitán " + getNombre() + " está navegando el barco por " + millas + " millas.");
    }
}

public class TransporteAnfibio extends Conductor implements ITerrestre,IAcuatico,IAereo{


    @Override
    public void navegar(double millas) {
        System.out.println(getNombre() + " navega el transporte anfibio en el agua por " + millas + " millas.");
    }

    @Override
    public void volar(double kilometros) {
        System.out.println(getNombre() + " vuela el transporte anfibio en el aire por " + kilometros + " kilómetros.");
    }

    @Override
    public void conducir(double kilometros) {
        System.out.println(getNombre() + " conduce el transporte anfibio en tierra por " + kilometros + " kilómetros.");
    }
}

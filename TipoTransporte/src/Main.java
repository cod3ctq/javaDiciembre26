//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
  Auto chofer = new Auto();
  chofer.setNombre("Mosqueira");
  chofer.setLicencia("TipoA");
  chofer.setFechaNac("Diciembre");
        System.out.println(chofer);
chofer.conducir(120.5);


Barco capitan = new Barco();
capitan.setNombre("Barba Blanca");
capitan.setLicencia("Acuaticos");
capitan.setFechaNac("Noviembre");
        System.out.println(capitan);
capitan.navegar(45.0);

Avion capitan2 = new Avion();
capitan2.setNombre("Alfredo");
capitan2.setLicencia("Aereos");
capitan2.setFechaNac("Octubre");
        System.out.println(capitan2);
capitan2.volar(850.2);

        TransporteAnfibio operador = new TransporteAnfibio();
        operador.setNombre("Carlos");
        operador.setLicencia("Multimodal");
        operador.setFechaNac("Enero");
        System.out.println(operador);
        operador.conducir(30.0);
        operador.navegar(15.5);
        operador.volar(200.0);




    }
}
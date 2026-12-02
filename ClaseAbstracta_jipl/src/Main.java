//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        // No puede instanciarse por estar incompleta, es decir, no se puede crear un objeto de esta clase
        //Profesionista pr = new Profesionista() {}
        //pr.trabajar(); // no se puede llamar al metodo abstracto, ya que no tiene implementacion

        // El proposito de una clase abstracta es HEREDAR
//        Medico med = new Medico(); // si es posible instanciar la clase hija, ya que esta si tiene implementado el metodo abstracto
//        med.trabajar();
//        System.out.println("-----------------------------------");
//
//        Arquitecto arq = new Arquitecto();
//        arq.trabajar();
    PagoEfectivo efectivo = new PagoEfectivo(120,200);
    efectivo.procesarPago();

    PagoTarjeta tarjeta = new PagoTarjeta(599, "9234567890123456","2861");
    tarjeta.procesarPago();

    // Una clase abstracta define una estructura base / comun con almenos
        // un metodo abstracto que debera ser resuelto por todas las clases que la especializen es decir que la hereden

    }

}
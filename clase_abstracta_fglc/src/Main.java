//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //No puede instanciarse por estar "incompleta".
//        Profesionista pr = new Profesionista();
        //El propocito de una clase abstracta es HEREDAR

//        Medico med = new Medico(); //Si es posible crear un objeto de la clase hija
//        med.trabajar();
//
//        System.out.println("------------------------------------>");
//        Arquitecto arq = new Arquitecto();
//        arq.trabajar();

        PagoEfectivo efectivo = new PagoEfectivo(120,200);
//        efectivo.procesarPago();

        PagoTarjeta tarjeta = new PagoTarjeta(599,"3789012345678901","4296");
        tarjeta.procesarPago();
        //Una clase abstracta define una estructura base / comun
        //con al menos 1 metdoso abstracto que debera ser resuelto
        //por todas las clases que la especialicen (hereden)



















    }
}
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        //No puede instanciarse, por estar "incompleta"
        //Profesionista pr = new Profesionista();
        //pr.trabajar();

        //El proposito de una clase abstracta es HEREDAR

//        Medico med = new Medico(); //Si es posible crear un objeto de la clase hija
//        med.trabajar();
//
//        System.out.println("-----------------------------------");
//
//        Arquitecto arq = new Arquitecto();
//        arq.trabajar();



        PagoEfectivo efectivo = new PagoEfectivo(120,100);
        //efectivo.procesarPago();

        PagoTarjeta tarjeta = new PagoTarjeta(599,"9234567890123456","2861");

        tarjeta.procesarPago();


        //Una clase abstracta define una estructura base/comun
        //con al menos 1 metodo abstracto que debera ser resuelto
        //por todas las clases que la especialicen (hereden)

    }
}
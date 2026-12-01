import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        String mensaje = "hola java";

        //Nombredelaclase objeto = new Constructor
        MemoriaUSB u1 = new MemoriaUSB(); //objeto vacio

        MemoriaUSB u2 = new MemoriaUSB(967.7,"A-DATA",100.00,3,650); //objeto lleno
        System.out.println(u1); //estado del objeto
        System.out.println(u2); //estado del objeto
        //El estado del objeto se expresa a traves de sus atributos

        //Asignar valores a los atributos del objeto vacio
        //Setter: Asignar valores a los atributos del objeto
        u1.setMarca("Kingston");
        u1.setCapacidad(512.00);
        u1.setUtilizado(84.00);
        u1.setVersionUsb(3);
        u1.setVelLectura(650);

        u2.setMarca("Samsung");
        u2.setCapacidad(128.00);
        u2.setUtilizado(30.00);
        u2.setVersionUsb(3);
        u2.setVelLectura(650);

        System.out.println(u2);

        //getter : Obtener/leer un valor de los atributos del objeto
        System.out.println(u1.getMarca());

        //Instanciar 2 objetos de la nueva clase
        //1 vacio y otro lleno
        //El objeto vacio deberas llenarlo a traves de setters

//-------------------------------------------------------------------------------

        ReproductorUSBMp3 repo1 = new ReproductorUSBMp3();

        ReproductorUSBMp3 repo2 = new ReproductorUSBMp3(512,"Pantech",60,2,100,"AA",
                "Play/Pausa, >>, <<, ||","50","jack 3.5mm");

        //Reutilizando los miembros de la clase padre a traves de la clase
        //hija
//        repo1.setMarca("Sony");
//        repo1.setCapacidad(468);
//        repo1.setUtilizado(468.00);
//        repo1.setVersionUsb(2);
//        repo1.setVelLectura(100);


        System.out.println(repo1.getCapacidad());
        System.out.println(repo1.getMarca());
        System.out.println(repo1.getUtilizado());
        System.out.println(repo1.getVelLectura());
        System.out.println(repo1.getVersionUsb());

        System.out.println(repo2);















    }
}
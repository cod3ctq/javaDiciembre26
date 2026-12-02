import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        String mensaje = "hola java";


        //Nombredelaclase objeto = new Constructor
        MemoriaUSB u1 = new MemoriaUSB();//objeto vacio
        MemoriaUSB u2 = new MemoriaUSB(967.7,"A-DATA",100.00,3,650);//objeto vacio

        System.out.println(u1);//estado del olbjeto
        System.out.println(u2);//estado del olbjeto
        //El estado del objeto se expresa a traves de sus atributos

        //Asignar valores a los atributos del objeto vacio
        //Setter:Asigna valores a los atributos del objeto
        u1.setMarca("Kingston");
        u1.setCapacidad(512.00);
        u1.setUtilizado(84.00);
        u1.setVersonUsb(3);
        u1.setVelLectura(650);
        System.out.println(u1);

        u2.setCapacidad(2048);
        System.out.println(u2);

        //Obtener o leer un valor de los atributos del objeto
        System.out.println(u1.getMarca());
        System.out.println();

//        Scanner sc = new Scanner(System.in);
//        String mensaje = "hola java";
//        CuentaBancaria c1 = new CuentaBancaria();
//        CuentaBancaria c2 = new CuentaBancaria("Juanito","ukn260544rt","Credito",50256.20,"194637295574448");
//        System.out.println(c2);
//        System.out.println(c1);

        ReproductorUSBMp3 reppro1 = new ReproductorUSBMp3();
        ReproductorUSBMp3 reppro2 = new ReproductorUSBMp3(512,"Pantech",60,2,100,"AA","Play/Pausa,>>, <<,||","50","jack 3.5");
        reppro1.setCapacidad(468);
        reppro1.setMarca("Sony");
        reppro1.setUtilizado(468.00);
        reppro1.setVersonUsb(2);
        reppro1.setVelLectura(100);

        System.out.println(reppro2);

        System.out.println(reppro1.getCapacidad());
        System.out.println(reppro1.getMarca());
        System.out.println(reppro1.getUtilizado());
        System.out.println(reppro1.getVelLectura());
        System.out.println(reppro1.getVersonUsb());







    }
}
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String mensaje = "hola java";

        //Nombre de la classe objeto = new Constructor
        MemoriaUSB u1 = new MemoriaUSB();
        MemoriaUSB u2 = new MemoriaUSB(967.1, "Kingston", 100.0, 3, 650);

        System.out.println(u1); //estado del objeto
        System.out.println(u2); //estado del objeto
        // El estado del objeto se expresa atravez de sus atributos, por lo que es necesario crear un metodo que nos permita mostrar el estado del objeto
        // Asignar valores a los atributos del objeto  u1
        u1.setCapacidad(512.00);
        u1.setMarca("SanDisk");
        u1.setUtilzado(84.00);
        u1.setVersionUsb(3);
        u1.setVellectura(650);

        u2.setCapacidad(2048.00);
        u2.setMarca("Crucial");
        u2.setUtilzado(1024.00);
        u2.setVersionUsb(3);
        u2.setVellectura(850);

        System.out.println(u1);
        System.out.println(u2);
        //obtener/leer un valor de los atributos del objeto
        System.out.println(u1.getMarca());

        System.out.println(u1.getVersionUsb());

        //instanciar 2 onjetos de la prueba de la clase CuentaBancaria
        // 1 vacio y otro lleno
        // El objeto vacio deberas de llenarlo a travez de setters
        CuentaBancaria c1 = new CuentaBancaria();
        CuentaBancaria c2 = new CuentaBancaria("Juan Pérez", "JPER850101HDFLNR0", "crédito", 10000.0, "123456789");

        c1.setNombre("María García");
        c1.setRFC("MARG850101HDFLNR0");
        c1.setProducto("débito");
        c1.setSaldo(5000.0);
        c1.setNumeroCuenta("987654321");

        System.out.println(c1);
        System.out.println(c2);



        ReproductorUSBMP3 repo1= new ReproductorUSBMP3();
        ReproductorUSBMP3 repo2 = new ReproductorUSBMP3(200.00, "Sony", 125.00, 3, 100, "Li-ion", "Play/Pausa >><<", "LCD", "Jack 3.5mm");
        // Reutilizando los miembros de la clase padre a travez de la clase Hija, es decir, la clase hija hereda los atributos y metodos de la clase padre
//
//        repo1.setCapacidad(200.00);
//        repo1.setMarca("Sony");
//        repo1.setUtilzado(125.00);
//        repo1.setVersionUsb(3);
//        repo1.setVellectura(100);



        System.out.println(repo1.getCapacidad());
        System.out.println(repo1.getMarca());
        System.out.println(repo1.getUtilzado());
        System.out.println(repo1.getVersionUsb());
        System.out.println(repo1.getVellectura());

        System.out.println(repo2);

    }
}
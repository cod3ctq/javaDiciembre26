//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        //objeto de la clase padre
//Boleto boleto =new Boleto();
//
////Accede a mimbros nativos/propios de la clase padre
//boleto.setBoleto(30);
//boleto.setPrecio(100);
//
//BoletoRifa hijo1 = new BoletoRifa(10, 20, "Pedro");
////Accede a miembros heredados de la clase padre
//
//hijo1.setBoleto(20);
//hijo1.setPrecio(50);
////Accede a un mimbro naivo de la clase hija
//hijo1.setCliente("Juan");
//
//BoletoCine bolCine = new BoletoCine(40, 100, "Doomsday", 10);
//    bolCine.setBoleto(50);
//    bolCine.setPrecio(200);
//
//
//    //Miembro nativo de la clase hija
//    bolCine.setPelicula("Doomsday");

//Celular c1 = new Celular();
//    c1.llamar("1234567890");
//    c1.enviarMensaje("1234567890", "Hola, ¿cómo estás?");

//    Smartphone s1 = new Smartphone();
//    s1.llamar("0987654321");
//    s1.enviarMensaje("0987654321", "Hola, ¿qué tal?");

    // Crear un objeto individual primero para ser usado en el constructor del objeto Smartphone
//    Pantalla display = new Pantalla (6.5, "2K",60,1500);
//    Camara cam = new Camara(12, 3, "Óptico", "Gran Angular", 800);
//// construye el objeto completo complejo a partir de otros objetos mas simples
//    Smartphone s1 = new Smartphone("iPhone 18", "Apple", 1200.0, "123456789012345", "iOS", display, cam);
//        System.out.println(s1);
//    System.out.println(s1.toString());
//    System.out.println("Sistema operativo: " + s1.getSistemaOperativo());
//    System.out.println("Pantalla: " + s1.getPantalla().toString());
//    System.out.println("Cámara: " + s1.getCam().toString());
//


        //Ejercicio
        /*

        Modelar un objeto o situacion donde se aplique la composicion.:
        Laptop vs Laptop Gaming :


         */

        Laptop lap1= new Laptop("Dell", "XPS 15", 1500.0, 16);
        lap1.ejecutarPrograma("Windows 11");
        System.out.println(lap1);


        Pantalla pantallaGaming = new Pantalla(15.6, "4K", 144, 500);

        TarjetaGrafica rtx = new TarjetaGrafica("NVIDIA", "RTX 3080", 10, true);

        LaptopGaming lapGamer = new LaptopGaming("ASUS", "ROG Strix", 32000.0, 32, true, pantallaGaming, rtx);
        lapGamer.ejecutarPrograma("Resident Evil"); // Sobreescrito
        lapGamer.ejecutarPrograma("Resident Evil", true); // Sobrecargado
        System.out.println(lapGamer);

    }




}





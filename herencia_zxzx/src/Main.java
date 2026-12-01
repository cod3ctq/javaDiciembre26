//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        //Objeto de la clase padre
//        Boleto boleto = new Boleto();
//
//        //Accede a miembros nativos/propios de la clase padre
//        boleto.setNumBoleto(30);
//        boleto.setPrecio(100);
//
//        BoletoRifa hijo1 = new BoletoRifa(10,20,"Pepito");
//        //Accede a miembros heredados de la clase padre
//        hijo1.setNumBoleto(10);
//        hijo1.setPrecio(10);
//
//        //Accede a un miembro nativo de la clase hija
//        hijo1.setCliente("Pablo Marmol");
//
//
//        BoletoCine bolCine = new BoletoCine(40,150,"Titanic",15);
//        bolCine.setNumBoleto(30);
//        bolCine.setPrecio(100);
//
//        //Miembro nativo de la clase hija
//        bolCine.setPelicula("Avatar");

        //-------------------------------------------------------------
        Celular c1 = new Celular();

        c1.llamar("98765423");
        c1.mandarMensaje("098765431","Hola Java");


        //Crea el objeto individual primero, para ser usado despues
        Pantalla display = new Pantalla(8.2,"2K",90,1200);
        Camara cam1 = new Camara(200,10,"Optico","Macro", 4000);


        //Construye el objeto complejo a partir de otros objetos mas simples
        Smartphone s1 =
                new Smartphone("Iphone 15","Apple",16000.00,"1209872938923498","iOs",display,cam1);

        System.out.println(s1);


        //Modelar un objeto o situacion donde se aplique la composicion.

        //   Laptop  vs Laptop Gamer  :















    }
}
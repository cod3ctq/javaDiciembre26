//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Obhjeto de la clase padre
Boleto boleto = new Boleto();
boleto.setNumBoleto(30);
boleto.setPrecio(100);
//Accede a miembros nativos/propios de la clase padre
        BoletoRifa hijo1 = new BoletoRifa(10,20,"Juan");
        //Accede a miembros heredados de la clase padre
        hijo1.setNumBoleto(10);
        hijo1.setPrecio(10);
        //Accede a un miembro nativo de la clase hija
        hijo1.setCliente("Pablo Marmol");


        Boletocine bolcine = new Boletocine(40,150,"Coraline",15);
        bolcine.setNumBoleto(30);
        bolcine.setPrecio(100);
        bolcine.setPelicula("Moana");
//
        Celular c1 = new Celular();
        c1.llamar("145854656");
        c1.mandarMensaje("0145214562145","Hola Java");
Smartphone s1 = new Smartphone();
        s1.llamar("15875456");
        s1.mandarMensaje("9854263","Hola desde java");


        //Crea el objeto individual primero para ser usado despues
        Pantalla display = new Pantalla(8.2,"2k",90,12000);
        Camara cam1 = new Camara(200,10,"optico","Macro",4000);
        //Construye el objeto complejo apartir de otros mas simples
        Smartphone s2 = new Smartphone("Iphon 15", "Apple",16000.00,"158965262362","i0s",display,cam1);
            System.out.println(s2);

            //Modelar un objeto o situacion donde se aplique la composicion
            //Laptop  vs Laptop Gamer

         Gamer compo = new Gamer("Intelcore","AMD Radeon",16,display,"cooler liquido","99wh");
        System.out.println(compo);




    }
}
import java.util.Scanner;

//            ES UN CELULAR
public class Smartphone extends Celular{

    String sistemaOperativo;

    //Composicion : Define una relacion TIENE-UN
    Pantalla pantalla;
    Camara cam;

    //Sobrecarga de argumentos : definicion de varios metodos con el mismo nombre
    //pero distintas formas.

    public Smartphone(){}

    public Smartphone(String modelo, String marca, double precio, String imei, String sistemaOperativo) {
        super(modelo, marca, precio, imei);
        this.sistemaOperativo = sistemaOperativo;
    }

    public Smartphone(String modelo, String marca, double precio, String imei, String sistemaOperativo, Pantalla pantalla, Camara cam) {
        super(modelo, marca, precio, imei);
        this.sistemaOperativo = sistemaOperativo;
        this.pantalla = pantalla;
        this.cam = cam;
    }

    public Pantalla getPantalla() {
        return pantalla;
    }

    public void setPantalla(Pantalla pantalla) {
        this.pantalla = pantalla;
    }

    public Camara getCam() {
        return cam;
    }

    public void setCam(Camara cam) {
        this.cam = cam;
    }

    public String getSistemaOperativo() {
        return sistemaOperativo;
    }

    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }


    @Override
    public String toString() {
        return "Smartphone{" +
                "sistemaOperativo='" + sistemaOperativo + '\'' +
                ", pantalla=" + pantalla +
                ", cam=" + cam +
                ", modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                ", precio=" + precio +
                ", imei='" + imei + '\'' +
                '}';
    }

    //sobreescritura : Redefinir/reemplazar la logica de un metodo
    @Override
    public void llamar(String numero){
        Scanner scan = new Scanner(System.in);
        System.out.println("Llamar mediante:");
        System.out.println("1 - Red Operador");
        System.out.println("2 - Whatsapp");
        System.out.println("3 - Telegram");
        System.out.println("4 - Messenger");
        System.out.println("5 - Instagram");
        System.out.println("Selecciona una opcion");
        int selec = scan.nextInt();

        switch(selec){
            case 1 :
                System.out.println("Llamada por Red de Operador");
                break;
            case 2 :
                System.out.println("Llamada por Whatsapp");
                break;
            case 3 :
                System.out.println("Llamada por Telegram");
                break;
            case 4 :
                System.out.println("Llamada por Messenger");
                break;
            case 5 :
                System.out.println("Llamada por Instagram");
                break;
        }
    }

    //Sobrecarga: define metodos con el mismo nombre pero distinta forma
    public void llamar(String numero, String extension){

    }

    public String llamar(String numero, int extension){
        return "";
    }

    public void mandarMensaje(String numero, String mensaje){
        System.out.println("Enviando : ["+mensaje+"] \n"
                +"al numero : "+ numero);
    }

    //Polimorfismo : Capacidad de distintos objetos para responder de manera diferente
    //al mismo o llamada de metodo

       /*
       Sobreescritura : metodos con el mismo nombre, pero procedimiento diferente
       sobrecarga : definicion de varios metodos con el mismo nombre, argumentos diferentes
       Mutacion de clases : Construccion de modelos concretos agregando comportamiento por herencia o interfaces
        */


}

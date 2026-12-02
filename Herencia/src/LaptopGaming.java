// ES UN CELULAR


import java.util.Scanner;

public class LaptopGaming extends Laptop {
//        String sistemaOperativo;
//
//        //Composicion : Define una relacion TIENE-UN
//        //Pantalla: tactil, pulgadas, resolucion, tipo de pantall, hetrts
//        Pantalla pantalla;
//        //megapixeles, zoom, tipozoom, tipolente, valorISO
//        Camara cam;
//
//
//        // sobrecarga de argumentos: definicion de varios metodos con el mismo nombre pero diferente cantidad de argumentos
//
//        public Smartphone(){
//
//        }
//
//    public Smartphone(String modelo, String marca, double precio, String IMEI, String sistemaOperativo) {
//        super(modelo, marca, precio, IMEI);
//        this.sistemaOperativo = sistemaOperativo;
//    }
//
//    public Smartphone(String modelo, String marca, double precio, String IMEI, String sistemaOperativo, Pantalla pantalla, Camara cam) {
//        super(modelo, marca, precio, IMEI);
//        this.sistemaOperativo = sistemaOperativo;
//        this.pantalla = pantalla;
//        this.cam = cam;
//    }
//
//    public Pantalla getPantalla() {
//        return pantalla;
//    }
//
//    public void setPantalla(Pantalla pantalla) {
//        this.pantalla = pantalla;
//    }
//
//    public Camara getCam() {
//        return cam;
//    }
//
//    public void setCam(Camara cam) {
//        this.cam = cam;
//    }
//
//    public String getSistemaOperativo() {
//        return sistemaOperativo;
//    }
//
//    public void setSistemaOperativo(String sistemaOperativo) {
//        this.sistemaOperativo = sistemaOperativo;
//    }
//
//    @Override
//    public String toString() {
//        return "Smartphone{" +
//                "sistemaOperativo='" + sistemaOperativo + '\'' +
//                ", pantalla=" + pantalla +
//                ", cam=" + cam +
//                ", modelo='" + modelo + '\'' +
//                ", marca='" + marca + '\'' +
//                ", precio=" + precio +
//                ", IMEI='" + IMEI + '\'' +
//                '}';
//    }
//
//    // Sobrecarga: define metodos con el mismo nombre pero distinta forma
//    public void llamar (String numero, String extension) {
//
//    }
//
//    @Override
//    public void llamar(String numero) {
//
//        Scanner scan = new Scanner(System.in);
//        System.out.println("llamar mediante: ");
//        System.out.println("1. Red operadora");
//        System.out.println("2. WhatsApp");
//        System.out.println("3. Telegram");
//        System.out.println("4. Messenger");
//        System.out.println("5. Instagram");
//        System.out.println("seleccione una opcion: ");
//        int select = scan.nextInt();
//        switch (select) {
//            case 1:
//                System.out.println("llamanda por red de operador");
//                break;
//            case 2:
//                System.out.println("llamanda por WhatsApp");
//                break;
//            case 3:
//                System.out.println("llamanda por Telegram");
//                break;
//            case 4:
//                System.out.println("llamanda por Messenger");
//                break;
//            case 5:
//                System.out.println("llamanda por Instagram");
//                break;
//        }
//    }
//
//
//
//        public void sistemaOperativo(String sistemaOperativo) {
//
//            System.out.println("El sistema operativo es: " + sistemaOperativo);
//
//        }

    // polimorfismo: Capacidad de que distintos objetos respondan de manera diferente al mismo mensaje o llamada de método.
            /*
            Sobreescritura: metodos con el mismo nombre, pero procedimiento diferente, en la clase padre y en la clase hija
            Sobrecarga: definicion de varios metodos con el mosmo nombre pero diferente cantidad de argumentos
             Mutacion de clases: construccion de modelos concretos agregando comportamiento por herencia o interfaces
             */
    boolean tecladoRGB;

    Pantalla pantalla;
    TarjetaGrafica gpu;

    public LaptopGaming() {

    }

    public LaptopGaming(String marca, String modelo, double precio, int ramGB, boolean tecladoRGB) {
        super(marca, modelo, precio, ramGB);
        this.tecladoRGB = tecladoRGB;
    }


    public LaptopGaming(String marca, String modelo, double precio, int ramGB, boolean tecladoRGB, Pantalla pantalla, TarjetaGrafica gpu) {
        super(marca, modelo, precio, ramGB);
        this.tecladoRGB = tecladoRGB;
        this.pantalla = pantalla;
        this.gpu = gpu;

    }

    public boolean isTecladoRGB() {
        return tecladoRGB;
    }

    public void setTecladoRGB(boolean tecladoRGB) {
        this.tecladoRGB = tecladoRGB;
    }

    public Pantalla getPantalla() {
        return pantalla;
    }

    public void setPantalla(Pantalla pantalla) {
        this.pantalla = pantalla;
    }

    public TarjetaGrafica getGpu() {
        return gpu;
    }

    public void setGpu(TarjetaGrafica gpu) {
        this.gpu = gpu;
    }
// Aqui (CLASE HIJA) Es donde se sobreresctibe
    @Override
    public void ejecutarPrograma(String programa) {
        System.out.println("Ejecutando el programa: " + programa + "Con aceleracion de la tarjeta grafica: " + gpu);
    }
}


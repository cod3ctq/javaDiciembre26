import java.util.Scanner;

public class Laptop {
//    String modelo;
//    String marca;
//    double precio;
//    String IMEI;
//
//    public Celular() {
//
//    }
//
//    public Celular(String modelo, String marca, double precio, String IMEI) {
//        this.modelo = modelo;
//        this.marca = marca;
//        this.precio = precio;
//        this.IMEI = IMEI;
//    }
//
//    public String getModelo() {
//        return modelo;
//    }
//
//    public void setModelo(String modelo) {
//        this.modelo = modelo;
//    }
//
//    public String getMarca() {
//        return marca;
//    }
//
//    public void setMarca(String marca) {
//        this.marca = marca;
//    }
//
//    public double getPrecio() {
//        return precio;
//    }
//
//    public void setPrecio(double precio) {
//        this.precio = precio;
//    }
//
//    public String getIMEI() {
//        return IMEI;
//    }
//
//    public void setIMEI(String IMEI) {
//        this.IMEI = IMEI;
//    }
//
//    @Override
//    public String toString() {
//        return "Celular{" +
//                "modelo='" + modelo + '\'' +
//                ", marca='" + marca + '\'' +
//                ", precio=" + precio +
//                ", IMEI='" + IMEI + '\'' +
//                '}';
//
//    }
//
//    // Las clases adquieren comportamiento de 3 maneras
//        /*
//         1. Metodos nativos (metodos nacidos dentro de la propia clase)
//         2. Metodos Heredados (se sobreescriben comunmente)
//         3. Metodos implementados (traidos de interfaces)
//         */
//    // Sobreescritura : redefinir/reemplazar la logica de un metodo heredado de la clase padre, para que se comporte de manera diferente en la clase hija
//
//    public void llamar(String numero) {
//        System.out.println("Llamando al numero: " + numero);
//    }
//
//        public void enviarMensaje (String numero, String mensaje){
//
//            System.out.println("enviando mensaje al numero: " + numero + " con el mensaje: \n" + mensaje);
//
//        }
String marca;
    String modelo;
    double precio;
    int RamGB;

    public Laptop() {

    }

    public Laptop(String marca, String modelo, double precio, int ramGB) {
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        RamGB = ramGB;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getRamGB() {
        return RamGB;
    }

    public void setRamGB(int ramGB) {
        RamGB = ramGB;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", precio=" + precio +
                ", RamGB=" + RamGB +
                '}';
    }
    public void ejecutarPrograma(String programa) {
        System.out.println("Ejecutando el programa: " + programa);
    }
}


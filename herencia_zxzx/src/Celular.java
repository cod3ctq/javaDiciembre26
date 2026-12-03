public class Celular {

    String modelo;
    String marca;
    double precio;
    String imei; //id unico

    public Celular(){}


    public Celular(String modelo, String marca, double precio, String imei) {
        this.modelo = modelo;
        this.marca = marca;
        this.precio = precio;
        this.imei = imei;
    }


    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getImei() {
        return imei;
    }

    public void setImei(String imei) {
        this.imei = imei;
    }

    @Override
    public String toString() {
        return "Celular{" +
                "modelo='" + modelo + '\'' +
                ", marca='" + marca + '\'' +
                ", precio=" + precio +
                ", imei='" + imei + '\'' +
                '}';
    }


    //Las clases adquieren comportamiento de 3 maneras
    /*
    1 - Metodos nativos (metodos nacidos dentro de la propia clase)
    2 - Metodos heredados (se sobreescriben comunmente)
    3 - Metodos implementados (traidos de interfaces)
     */

    //Comportamiento del objeto - COMO
    public void llamar(String numero){
        System.out.println("Llamando al numero ..."+numero);
    }


    public void mandarMensaje(String numero, String mensaje){
        System.out.println("Enviando : ["+mensaje+"] \n"
        +"al numero : "+ numero);
    }

}

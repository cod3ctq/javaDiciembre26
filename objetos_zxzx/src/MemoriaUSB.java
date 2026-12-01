
//Modelo, plantilla
//Sintetiza los aspectos importantes del objeto
//QUE - COMO
//Tambien es considerada un tipo de dato personalizado
public class MemoriaUSB {

    //QUE
    double capacidad; //1TB
    String marca;
    double utilizado; //69GB
    int versionUsb;
    int velLectura;

    //Miembros por default.

    //Constructores : Mecanismo para declarar estados inicialices de los objetos
    //Constructor vacio : No pide ningun argumento
    public MemoriaUSB(){


    }
    //Constructor lleno : Pide TODOS los valores
    public MemoriaUSB(double capacidad, String marca, double utilizado, int versionUsb, int velLectura) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.utilizado = utilizado;
        this.versionUsb = versionUsb;
        this.velLectura = velLectura;
    }

    //Getters & Setters : Encapsulamiento

    public double getCapacidad() {

        return capacidad;
    }

    public void setCapacidad(double capacidad) {
        this.capacidad = capacidad;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getUtilizado() {
        return utilizado;
    }

    public void setUtilizado(double utilizado) {
        this.utilizado = utilizado;
    }

    public int getVersionUsb() {
        return versionUsb;
    }

    public void setVersionUsb(int versionUsb) {
        this.versionUsb = versionUsb;
    }

    public int getVelLectura() {
        return velLectura;
    }

    public void setVelLectura(int velLectura) {
        this.velLectura = velLectura;
    }


    @Override
    public String toString() {
        return "MemoriaUSB{" +
                "capacidad=" + capacidad +
                ", marca='" + marca + '\'' +
                ", utilizado=" + utilizado +
                ", versionUsb=" + versionUsb +
                ", velLectura=" + velLectura +
                '}';
    }


}

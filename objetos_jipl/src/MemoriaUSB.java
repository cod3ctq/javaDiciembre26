//Modelo, plantilla
//sintetiza los apasectos importantes del objeto
// QUE-COMO
//Tambien es considerada un tipo de dato personalizado
public class MemoriaUSB {
        // QUE
    double capacidad;
    String marca;
    double utilzado;
    int versionUsb;
    int vellectura;


    //miembros por default
        // Constructores: Mecanismo para declarar estados iniciales de los objetos
    //Constructor vacio : no pide ningun argumento

    public MemoriaUSB() {
        // vacio
    }
    // constrctor lleno: pide todos los argumentos
    public MemoriaUSB(double capacidad, String marca, double utilzado, int versionUsb, int vellectura) {
        this.capacidad = capacidad;
        this.marca = marca;
        this.utilzado = utilzado;
        this.versionUsb = versionUsb;
        this.vellectura = vellectura;
    }
    //Getter & Setters: Encapsulamiento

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

    public double getUtilzado() {
        return utilzado;
    }

    public void setUtilzado(double utilzado) {
        this.utilzado = utilzado;
    }

    public int getVersionUsb() {
        return versionUsb;
    }

    public void setVersionUsb(int versionUsb) {
        this.versionUsb = versionUsb;
    }

    public int getVellectura() {
        return vellectura;
    }

    public void setVellectura(int vellectura) {
        this.vellectura = vellectura;
    }

    @Override
    public String toString() {
        return "MemoriaUSB{" +
                "capacidad=" + capacidad +
                ", marca='" + marca + '\'' +
                ", utilzado=" + utilzado +
                ", versionUsb=" + versionUsb +
                ", vellectura=" + vellectura +
                '}';
    }


}

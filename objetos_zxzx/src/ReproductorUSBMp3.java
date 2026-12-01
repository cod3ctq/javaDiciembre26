

//Herencia : Pilar de la POO, consiste en reutilizar el codigo de una clase
//en la construccion de otra.
//El proposito real de la herencia es la ESPECIALIZACION.

//La herencia define una relacion ES-UN
public class ReproductorUSBMp3 extends MemoriaUSB{

     String tipoBateria;
     String controles;
     String pantalla;
     String salida; //jack 3.5mm

    //Si no se crea ningun constructor, Java otorga el vacio por default
    public ReproductorUSBMp3(){}



    public ReproductorUSBMp3(double capacidad, String marca, double utilizado, int versionUsb, int velLectura, String tipoBateria, String controles, String pantalla, String salida) {
        super(capacidad, marca, utilizado, versionUsb, velLectura); //Llama al constructor de su clase padre
        this.tipoBateria = tipoBateria;
        this.controles = controles;
        this.pantalla = pantalla;
        this.salida = salida;
    }


    public String getTipoBateria() {
        return tipoBateria;
    }

    public void setTipoBateria(String tipoBateria) {
        this.tipoBateria = tipoBateria;
    }

    public String getControles() {
        return controles;
    }

    public void setControles(String controles) {
        this.controles = controles;
    }

    public String getPantalla() {
        return pantalla;
    }

    public void setPantalla(String pantalla) {
        this.pantalla = pantalla;
    }

    public String getSalida() {
        return salida;
    }

    public void setSalida(String salida) {
        this.salida = salida;
    }


    @Override
    public String toString() {
        return "ReproductorUSBMp3{" +
                "tipoBateria='" + tipoBateria + '\'' +
                ", controles='" + controles + '\'' +
                ", pantalla='" + pantalla + '\'' +
                ", salida='" + salida + '\'' +
                ", capacidad=" + capacidad +
                ", marca='" + marca + '\'' +
                ", utilizado=" + utilizado +
                ", versionUsb=" + versionUsb +
                ", velLectura=" + velLectura +
                '}';
    }
}

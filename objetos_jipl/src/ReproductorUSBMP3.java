// Herencia: Pilar de la POO, consiste en la capacidad de una clase de heredar atributos y métodos de otra clase.
// La clase que hereda se llama subclase o clase derivada, mientras que la clase de la que se hereda se llama superclase o clase base.
// El proposito real de la herecia es la ESPECIALIZACION, es decir, crear una clase más especializada a partir de una clase más general.
// La herencia define una relacion ES-UN
public class ReproductorUSBMP3 extends MemoriaUSB {

            String tipodeBateria;
            String controles;
            String Pantalla;
            String SalidaAudio; //jack 3.5mm
    // Si no se crea ningun constructor, Java otorga el vacio por default
public ReproductorUSBMP3() {
        // vacio
    }

    public ReproductorUSBMP3(double capacidad, String marca, double utilzado, int versionUsb, int vellectura, String tipodeBateria, String controles, String pantalla, String salidaAudio) {
        super(capacidad, marca, utilzado, versionUsb, vellectura); //llama al constructor de la clase padre
        this.tipodeBateria = tipodeBateria;
        this.controles = controles;
        this.Pantalla = pantalla;
        this.SalidaAudio = salidaAudio;
    }

    public String getTipodeBateria() {
        return tipodeBateria;
    }

    public void setTipodeBateria(String tipodeBateria) {
        this.tipodeBateria = tipodeBateria;
    }

    public String getControles() {
        return controles;
    }

    public void setControles(String controles) {
        this.controles = controles;
    }

    public String getPantalla() {
        return Pantalla;
    }

    public void setPantalla(String pantalla) {
        this.Pantalla = pantalla;
    }

    public String getSalidaAudio() {
        return SalidaAudio;
    }

    public void setSalidaAudio(String salidaAudio) {
        SalidaAudio = salidaAudio;
    }

    @Override
    public String toString() {
        return "ReproductorUSBMP3{" +
                "tipodeBateria='" + tipodeBateria + '\'' +
                ", controles='" + controles + '\'' +
                ", Pantalla='" + Pantalla + '\'' +
                ", SalidaAudio='" + SalidaAudio + '\'' +
                ", capacidad=" + capacidad +
                ", marca='" + marca + '\'' +
                ", utilzado=" + utilzado +
                ", versionUsb=" + versionUsb +
                ", vellectura=" + vellectura +
                '}';
    }
}

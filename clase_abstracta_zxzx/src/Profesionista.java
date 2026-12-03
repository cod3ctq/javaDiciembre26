
//Clase abstracta : Clase comun que contiene al menos 1 metodo abstracto
//Metodo abstracto : Metodo sin cuerpo/logica.
//No puede instanciarse -- no puedes crear objetos de dicha clase
public abstract class Profesionista {

    String nombre;
    String fechaNac;
    String carrera;
    String cedula;

    public Profesionista(){}

    public Profesionista(String nombre, String fechaNac, String carrera, String cedula) {
        this.nombre = nombre;
        this.fechaNac = fechaNac;
        this.carrera = carrera;
        this.cedula = cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }


    @Override
    public String toString() {
        return "Profesionista{" +
                "nombre='" + nombre + '\'' +
                ", fechaNac='" + fechaNac + '\'' +
                ", carrera='" + carrera + '\'' +
                ", cedula='" + cedula + '\'' +
                '}';
    }


    //COMO

    public abstract void trabajar();



}

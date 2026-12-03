public class Conductor {
    String nombre;
    String licencia;
    String fechaNac;

    public Conductor (){}

    public Conductor(String nombre, String licencia, String fechaNac) {
        this.nombre = nombre;
        this.licencia = licencia;
        this.fechaNac = fechaNac;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getLicencia() {
        return licencia;
    }

    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public String getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(String fechaNac) {
        this.fechaNac = fechaNac;
    }

    @Override
    public String toString() {
        return "Conductor{" +
                "nombre='" + nombre + '\'' +
                ", licencia='" + licencia + '\'' +
                ", fechaNac='" + fechaNac + '\'' +
                '}';
    }




}

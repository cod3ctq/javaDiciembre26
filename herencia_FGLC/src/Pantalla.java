public class Pantalla {
    double tamaño;
    String resolucion; //hd,fullhd,4k
    int frecActualizacion;
    int nits;
    public Pantalla(){}

    public Pantalla(double tamaño, String resolucion, int frecActualizacion, int nits) {
        this.tamaño = tamaño;
        this.resolucion = resolucion;
        this.frecActualizacion = frecActualizacion;
        this.nits = nits;
    }

    public double getTamaño() {
        return tamaño;
    }

    public void setTamaño(double tamaño) {
        this.tamaño = tamaño;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public int getFrecActualizacion() {
        return frecActualizacion;
    }

    public void setFrecActualizacion(int frecActualizacion) {
        this.frecActualizacion = frecActualizacion;
    }

    public int getNits() {
        return nits;
    }

    public void setNits(int nits) {
        this.nits = nits;
    }

    @Override
    public String toString() {
        return "Pantalla{" +
                "tamaño=" + tamaño +
                ", resolucion='" + resolucion + '\'' +
                ", frecActualizacion=" + frecActualizacion +
                ", nits=" + nits +
                '}';
    }
}

public class Pantalla {

    double tamanio;
    String resolucion; //Hd, fullhd, 4k
    int frecActualiacion;
    int nits;

    public Pantalla(){}

    public Pantalla(double tamanio, String resolucion, int frecActualiacion, int nits) {
        this.tamanio = tamanio;
        this.resolucion = resolucion;
        this.frecActualiacion = frecActualiacion;
        this.nits = nits;
    }

    public double getTamanio() {
        return tamanio;
    }

    public void setTamanio(double tamanio) {
        this.tamanio = tamanio;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public int getFrecActualiacion() {
        return frecActualiacion;
    }

    public void setFrecActualiacion(int frecActualiacion) {
        this.frecActualiacion = frecActualiacion;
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
                "tamanio=" + tamanio +
                ", resolucion='" + resolucion + '\'' +
                ", frecActualiacion=" + frecActualiacion +
                ", nits=" + nits +
                '}';
    }
}

public class Pantalla {
    double tamanio;
    String resolucion; //hd, full hd, 4k, 8k
    int frecactualizacion; //60hz, 120hz, 144hz, 240hz
    int nits;
//double tamanio;
//String resolucion; //hd, full hd, 4k, 8k
//    int frecactualizacion; //60hz, 120hz, 144hz, 240hz
//    int nits;
//
//    public Pantalla() {
//    }
//
//    public Pantalla(double tamanio, String resolucion, int frecactualizacion, int nits) {
//        this.tamanio = tamanio;
//        this.resolucion = resolucion;
//        this.frecactualizacion = frecactualizacion;
//        this.nits = nits;
//    }
//
//    public double getTamanio() {
//        return tamanio;
//    }
//
//    public void setTamanio(double tamanio) {
//        this.tamanio = tamanio;
//    }
//
//    public String getResolucion() {
//        return resolucion;
//    }
//
//    public void setResolucion(String resolucion) {
//        this.resolucion = resolucion;
//    }
//
//    public int getFrecactualizacion() {
//        return frecactualizacion;
//    }
//
//    public void setFrecactualizacion(int frecactualizacion) {
//        this.frecactualizacion = frecactualizacion;
//    }
//
//    public int getNits() {
//        return nits;
//    }
//
//    public void setNits(int nits) {
//        this.nits = nits;
//    }
//
//    @Override
//    public String toString() {
//        return "Pantalla{" +
//                "tamanio=" + tamanio +
//                ", resolucion='" + resolucion + '\'' +
//                ", frecactualizacion=" + frecactualizacion +
//                ", nits=" + nits +
//                '}';
//    }


    public Pantalla(double tamanio, String resolucion, int frecactualizacion, int nits) {
        this.tamanio = tamanio;
        this.resolucion = resolucion;
        this.frecactualizacion = frecactualizacion;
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

    public int getFrecactualizacion() {
        return frecactualizacion;
    }

    public void setFrecactualizacion(int frecactualizacion) {
        this.frecactualizacion = frecactualizacion;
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
                ", frecactualizacion=" + frecactualizacion +
                ", nits=" + nits +
                '}';
    }
}

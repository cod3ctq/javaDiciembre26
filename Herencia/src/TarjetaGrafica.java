public class TarjetaGrafica {

//    //megapixeles, zoom, tipozoom, tipolente, valorISO
//    int mpx;
//    int zoom;
//    String tipoZoom;
//    String tipoLente;
//    int valorISO;
//    public Camara() {
//    }
//
//    public Camara(int mpx, int zoom, String tipoZoom, String tipoLente, int valorISO) {
//        this.mpx = mpx;
//        this.zoom = zoom;
//        this.tipoZoom = tipoZoom;
//        this.tipoLente = tipoLente;
//        this.valorISO = valorISO;
//    }
//
//    public int getMpx() {
//        return mpx;
//    }
//
//    public void setMpx(int mpx) {
//        this.mpx = mpx;
//    }
//
//    public int getZoom() {
//        return zoom;
//    }
//
//    public void setZoom(int zoom) {
//        this.zoom = zoom;
//    }
//
//    public String getTipoZoom() {
//        return tipoZoom;
//    }
//
//    public void setTipoZoom(String tipoZoom) {
//        this.tipoZoom = tipoZoom;
//    }
//
//    public String getTipoLente() {
//        return tipoLente;
//    }
//
//    public void setTipoLente(String tipoLente) {
//        this.tipoLente = tipoLente;
//    }
//
//    public int getValorISO() {
//        return valorISO;
//    }
//
//    public void setValorISO(int valorISO) {
//        this.valorISO = valorISO;
//    }
//
//    @Override
//    public String toString() {
//        return "Camara{" +
//                "mpx=" + mpx +
//                ", zoom=" + zoom +
//                ", tipoZoom='" + tipoZoom + '\'' +
//                ", tipoLente='" + tipoLente + '\'' +
//                ", valorISO=" + valorISO +
//                '}';
//    }
    String marca;
    String modelo;
    int vramGB;
    boolean rayTracing;

    public TarjetaGrafica() {
    }

    public TarjetaGrafica(String marca, String modelo, int vramGB, boolean rayTracing) {
        this.marca = marca;
        this.modelo = modelo;
        this.vramGB = vramGB;
        this.rayTracing = rayTracing;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVramGB() {
        return vramGB;
    }

    public void setVramGB(int vramGB) {
        this.vramGB = vramGB;
    }

    public boolean isRayTracing() {
        return rayTracing;
    }

    public void setRayTracing(boolean rayTracing) {
        this.rayTracing = rayTracing;
    }

    @Override
    public String toString() {
        return "TarjetaGrafica{" +
                "marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", vramGB=" + vramGB +
                ", rayTracing=" + rayTracing +
                '}';
    }
}

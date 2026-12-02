public class Camara {

    int mpx;
    int zoom;
    String tipoZoom;
    String   tipoLente;
    int valorIso;

    public Camara(){}

    public Camara(int mpx, int zoom, String tipoZoom, String tipoLente, int valorIso) {
        this.mpx = mpx;
        this.zoom = zoom;
        this.tipoZoom = tipoZoom;
        this.tipoLente = tipoLente;
        this.valorIso = valorIso;
    }

    public int getMpx() {
        return mpx;
    }

    public void setMpx(int mpx) {
        this.mpx = mpx;
    }

    public int getZoom() {
        return zoom;
    }

    public void setZoom(int zoom) {
        this.zoom = zoom;
    }

    public String getTipoZoom() {
        return tipoZoom;
    }

    public void setTipoZoom(String tipoZoom) {
        this.tipoZoom = tipoZoom;
    }

    public String getTipoLente() {
        return tipoLente;
    }

    public void setTipoLente(String tipoLente) {
        this.tipoLente = tipoLente;
    }

    public int getValorIso() {
        return valorIso;
    }

    public void setValorIso(int valorIso) {
        this.valorIso = valorIso;
    }

    @Override
    public String toString() {
        return "Camara{" +
                "mpx=" + mpx +
                ", zoom=" + zoom +
                ", tipoZoom='" + tipoZoom + '\'' +
                ", tipoLente='" + tipoLente + '\'' +
                ", valorIso=" + valorIso +
                '}';
    }
}


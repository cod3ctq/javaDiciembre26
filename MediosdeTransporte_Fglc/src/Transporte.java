public class Transporte {

    String conductor;
    String numPlaca;
    String numPermiso;

    public Transporte(){}

    public Transporte(String conductor, String numPlaca, String numPermiso) {
        this.conductor = conductor;
        this.numPlaca = numPlaca;
        this.numPermiso = numPermiso;
    }

    public String getConductor() {
        return conductor;
    }

    public void setConductor(String conductor) {
        this.conductor = conductor;
    }

    public String getNumPlaca() {
        return numPlaca;
    }

    public void setNumPlaca(String numPlaca) {
        this.numPlaca = numPlaca;
    }

    public String getNumPermiso() {
        return numPermiso;
    }

    public void setNumPermiso(String numPermiso) {
        this.numPermiso = numPermiso;
    }

}

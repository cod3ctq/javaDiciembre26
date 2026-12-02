public class Gamer extends Laptop{
    String sistemaRefr;
    String bateria;

    public Gamer(){}

    public Gamer(String procesador, String tarjetaGafica, int ram, Pantalla pantalla, String sistemaRefr, String bateria) {
        super(procesador, tarjetaGafica, ram, pantalla);
        this.sistemaRefr = sistemaRefr;
        this.bateria = bateria;
    }


    public String getSistemaRefr() {
        return sistemaRefr;
    }

    public void setSistemaRefr(String sistemaRefr) {
        this.sistemaRefr = sistemaRefr;
    }

    public String getBateria() {
        return bateria;
    }

    public void setBateria(String bateria) {
        this.bateria = bateria;
    }

    @Override
    public String toString() {
        return "Gamer{" +
                "sistemaRefr='" + sistemaRefr + '\'' +
                ", bateria='" + bateria + '\'' +
                ", procesador='" + procesador + '\'' +
                ", tarjetaGafica='" + tarjetaGafica + '\'' +
                ", ram=" + ram +
                ", pantalla=" + pantalla +
                '}';
    }
}

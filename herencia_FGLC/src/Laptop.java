public class Laptop {
    String procesador;
    String tarjetaGafica;
    int ram;
    Pantalla pantalla;
    public Laptop(){}

    public Laptop(String procesador, String tarjetaGafica, int ram, Pantalla pantalla) {
        this.procesador = procesador;
        this.tarjetaGafica = tarjetaGafica;
        this.ram = ram;
        this.pantalla = pantalla;
    }

    public String getProcesador() {
        return procesador;
    }

    public void setProcesador(String procesador) {
        this.procesador = procesador;
    }

    public String getTarjetaGafica() {
        return tarjetaGafica;
    }

    public void setTarjetaGafica(String tarjetaGafica) {
        this.tarjetaGafica = tarjetaGafica;
    }

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public Pantalla getPantalla() {
        return pantalla;
    }

    public void setPantalla(Pantalla pantalla) {
        this.pantalla = pantalla;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "procesador='" + procesador + '\'' +
                ", tarjetaGafica='" + tarjetaGafica + '\'' +
                ", ram=" + ram +
                ", pantalla=" + pantalla +
                '}';
    }
}



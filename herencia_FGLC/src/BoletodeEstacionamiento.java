public class BoletodeEstacionamiento extends Boleto {

    String ingreso;
    String Salida;

    public BoletodeEstacionamiento() {
    }

    public BoletodeEstacionamiento(int numBoleto, double precio, String ingreso, String salida) {
        super(numBoleto, precio);
        this.ingreso = ingreso;
        Salida = salida;
    }

    public String getIngreso() {
        return ingreso;
    }

    public void setIngreso(String ingreso) {
        this.ingreso = ingreso;
    }

    public String getSalida() {
        return Salida;
    }

    public void setSalida(String salida) {
        Salida = salida;
    }


    @Override
    public String toString() {
        return "BoletodeEstacionamiento{" +
                "ingreso='" + ingreso + '\'' +
                ", Salida='" + Salida + '\'' +
                ", numBoleto=" + numBoleto +
                ", precio=" + precio +
                '}';
    }
}

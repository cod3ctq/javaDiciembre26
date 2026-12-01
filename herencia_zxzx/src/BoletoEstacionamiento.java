public class BoletoEstacionamiento extends Boleto{

    String ingreso;
    String salida;

    public BoletoEstacionamiento(){}

    public BoletoEstacionamiento(int numBoleto, double precio, String salida, String ingreso) {
        super(numBoleto, precio);
        this.salida = salida;
        this.ingreso = ingreso;
    }

    public String getIngreso() {
        return ingreso;
    }

    public void setIngreso(String ingreso) {
        this.ingreso = ingreso;
    }

    public String getSalida() {
        return salida;
    }

    public void setSalida(String salida) {
        this.salida = salida;
    }

    @Override
    public String toString() {
        return "BoletoEstacionamiento{" +
                "ingreso='" + ingreso + '\'' +
                ", salida='" + salida + '\'' +
                '}';
    }
}

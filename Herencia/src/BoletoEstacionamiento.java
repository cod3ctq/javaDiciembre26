public class BoletoEstacionamiento extends Boleto {

    String horaEntrada;
    String horaSalida;
    public BoletoEstacionamiento (){

    }

    public BoletoEstacionamiento(int boleto, double precio, String horaEntrada) {
        super(boleto, precio);
        this.horaEntrada = horaEntrada;
    }

    public String getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(String horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public String getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(String horaSalida) {
        this.horaSalida = horaSalida;
    }

    @Override
    public String toString() {
        return "BoletoEstacionamiento{" +
                "horaEntrada='" + horaEntrada + '\'' +
                ", horaSalida='" + horaSalida + '\'' +
                ", Boleto=" + Boleto +
                ", precio=" + precio +
                '}';
    }
}

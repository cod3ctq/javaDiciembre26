public class BoletoRifa extends Boleto{
    String cliente;

    public BoletoRifa(){

    }

    public BoletoRifa(int boleto, double precio, String cliente) {
        super(boleto, precio);
        this.cliente = cliente;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "BoletoRifa{" +
                "cliente='" + cliente + '\'' +
                '}';
    }
}

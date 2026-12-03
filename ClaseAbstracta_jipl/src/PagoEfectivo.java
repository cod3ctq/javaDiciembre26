public class PagoEfectivo extends MetodoPago {
            double efectivoRecibido;
            double cambio;

    public PagoEfectivo(double montoporPagar, double efectivoRecibido) {
        super(montoporPagar);
        this.efectivoRecibido = efectivoRecibido;
    }

    @Override
    public boolean procesarPago() {

        boolean pagado = false;
        // Validar que me alcance
        if (efectivoRecibido<= montoporPagar){
            System.out.println("Insuficiente");
            pagado = false;
        }
        cambio = efectivoRecibido - montoporPagar;
        System.out.println("Cambio recibido: " + efectivoRecibido);
        System.out.println("Cambio : $" + cambio);
        pagado = true;
        return pagado;



    }



}

public class PagoEfectivo extends MetodoPago{

    double efectivoRecibido;
    double cambio;


    public PagoEfectivo(double montoPorPagar, double efectivoRecibido) {
        super(montoPorPagar);
        this.efectivoRecibido = efectivoRecibido;
    }

    @Override
    public boolean procesarPago() {
        boolean pagado = false;
        //validar que me alcance
        if(efectivoRecibido < montoPorPagar){
            System.out.println("Insuficiente");
            pagado = false;
        }
        //procesa el pago
        cambio = efectivoRecibido - montoPorPagar;
        System.out.println("Efectivo recibido :$"+efectivoRecibido);
        System.out.println("Cambio :$"+cambio);
        pagado = true;

        return pagado;
    }

}

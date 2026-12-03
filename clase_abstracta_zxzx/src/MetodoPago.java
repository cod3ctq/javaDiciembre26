public abstract class MetodoPago {


    double montoPorPagar;

    public MetodoPago(){}

    public MetodoPago(double montoPorPagar) {
        this.montoPorPagar = montoPorPagar;
    }

    public double getMontoPorPagar() {
        return montoPorPagar;
    }

    public void setMontoPorPagar(double montoPorPagar) {
        this.montoPorPagar = montoPorPagar;
    }

    @Override
    public String toString() {
        return "MetodoPago{" +
                "montoPorPagar=" + montoPorPagar +
                '}';
    }

    //Cada metodo de pago debera implementar su propio procedimiento
    public abstract boolean procesarPago();
}

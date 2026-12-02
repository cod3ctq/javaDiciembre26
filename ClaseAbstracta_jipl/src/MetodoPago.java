public abstract class MetodoPago {
    double montoporPagar;


    public MetodoPago() {
    }

    public MetodoPago(double montoporPagar) {
        this.montoporPagar = montoporPagar;
    }

    public double getMontoporPagar() {
        return montoporPagar;
    }

    public void setMontoporPagar(double montoporPagar) {
        this.montoporPagar = montoporPagar;
    }

    @Override
    public String toString() {
        return "MetodoPago{" +
                "montoporPagar=" + montoporPagar +
                '}';
    }
    // Cada metodo de pago debera implementar su propio procedimiento de pago, es decir, cada metodo de pago tendra su propia logica de pago
    public abstract boolean procesarPago();

}

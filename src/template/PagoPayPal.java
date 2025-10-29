package template;

public class PagoPayPal extends PagoTemplate {

    private String emailCuenta;

    public PagoPayPal(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    @Override
    protected void validarDatos() {
        System.out.println("[VALIDACIÓN PAYPAL] Verificando cuenta: " + emailCuenta);
    }

    @Override
    protected void realizarPago(double monto) {
        System.out.println("[PROCESO PAYPAL] Realizando pago de $" + monto + " mediante PayPal.");
    }

    @Override
    protected void confirmarPago() {
        System.out.println("[CONFIRMACIÓN PAYPAL] Pago confirmado por PayPal.");
    }
}


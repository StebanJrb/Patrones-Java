package template;

public class PagoTarjeta extends PagoTemplate {

    private String numeroTarjeta;
    private String titular;
    private String fechaExp;

    public PagoTarjeta(String numeroTarjeta, String titular, String fechaExp) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.fechaExp = fechaExp;
    }

    @Override
    protected void validarDatos() {
        System.out.println("[VALIDACIÓN TARJETA] Verificando número y fecha de expiración...");
    }

    @Override
    protected void realizarPago(double monto) {
        System.out.println("[PROCESO TARJETA] Realizando pago de $" + monto + " con tarjeta de " + titular + ".");
    }

    @Override
    protected void confirmarPago() {
        System.out.println("[CONFIRMACIÓN TARJETA] Pago aprobado por el banco.");
    }
}


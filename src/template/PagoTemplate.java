package template;

/**
 * Clase abstracta que define la estructura del proceso de pago.
 */
public abstract class PagoTemplate {

    // Método plantilla (define el flujo general)
    public final void procesarPago(double monto) {
        validarDatos();
        realizarPago(monto);
        confirmarPago();
        enviarRecibo();
        System.out.println("=======================================");
    }

    // Pasos abstractos que cada tipo de pago implementa
    protected abstract void validarDatos();
    protected abstract void realizarPago(double monto);
    protected abstract void confirmarPago();

    // Paso común
    protected void enviarRecibo() {
        System.out.println("[INFO] Enviando recibo electrónico al cliente...");
    }
}


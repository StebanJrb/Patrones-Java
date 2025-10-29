package template;

/**
 * Clase de utilidad que simula la ejecución del proceso de pago
 * con distintos métodos.
 */
public class GestorPagos {

    public void ejecutarPagos() {
        System.out.println("=== PROCESO DE PAGO CON TARJETA ===");
        PagoTemplate pagoTarjeta = new PagoTarjeta("1234-5678-9999", "Juan Pérez", "12/28");
        pagoTarjeta.procesarPago(299.99);

        System.out.println("=== PROCESO DE PAGO CON PAYPAL ===");
        PagoTemplate pagoPayPal = new PagoPayPal("cliente@correo.com");
        pagoPayPal.procesarPago(89.50);
    }
}


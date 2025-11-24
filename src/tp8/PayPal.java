package tp8;

public class PayPal implements Pago {

    private String emailCuenta;

    public PayPal(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    public String getEmailCuenta() {
        return emailCuenta;
    }

    public void setEmailCuenta(String emailCuenta) {
        this.emailCuenta = emailCuenta;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando con PayPal (" + emailCuenta + ")");
        System.out.println("Monto a pagar: $" + monto);
        System.out.println("Pago procesado correctamente con PayPal.");
    }
}

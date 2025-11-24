package tp8;

public class TarjetaCredito implements PagoConDescuento {

    private String numeroTarjeta;
    private String titular;
    private double porcentajeDescuento; // por ejemplo 10 = 10%

    public TarjetaCredito(String numeroTarjeta, String titular, double porcentajeDescuento) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
        this.porcentajeDescuento = porcentajeDescuento;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getPorcentajeDescuento() {
        return porcentajeDescuento;
    }

    public void setPorcentajeDescuento(double porcentajeDescuento) {
        this.porcentajeDescuento = porcentajeDescuento;
    }

    @Override
    public double aplicarDescuento(double monto) {
        return monto - (monto * porcentajeDescuento / 100.0);
    }

    @Override
    public void procesarPago(double monto) {
        double montoConDescuento = aplicarDescuento(monto);
        System.out.println("Pagando con Tarjeta de Crédito de " + titular);
        System.out.println("Monto original: $" + monto);
        System.out.println("Descuento aplicado: " + porcentajeDescuento + "%");
        System.out.println("Monto final: $" + montoConDescuento);
    }
}

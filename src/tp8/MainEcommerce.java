package tp8;

public class MainEcommerce {

    public static void main(String[] args) {
        Cliente cliente = new Cliente("Sofi", "sofi@example.com");

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse gamer", 15000));
        pedido.agregarProducto(new Producto("Teclado mecánico", 45000));

        System.out.println("----- Detalle del pedido -----");
        for (Producto p : pedido.getProductos()) {
            System.out.println(p);
        }
        System.out.println("Total pedido: $" + pedido.calcularTotal());

        // Cambiamos el estado del pedido y se notifica al cliente
        pedido.setEstado("PAGADO");
        pedido.setEstado("ENVIADO");

        System.out.println();
        System.out.println("----- Pago con Tarjeta de Crédito -----");
        TarjetaCredito tarjeta = new TarjetaCredito("1234-5678-9012-3456",
                                                    "Sofi",
                                                    10.0); // 10% de descuento
        tarjeta.procesarPago(pedido.calcularTotal());

        System.out.println();
        System.out.println("----- Pago con PayPal -----");
        PayPal paypal = new PayPal("sofi@paypal.com");
        paypal.procesarPago(pedido.calcularTotal());
    }
}

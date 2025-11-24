package tp8;

import java.util.ArrayList;
import java.util.List;

public class Pedido implements Pagable {

    private Cliente cliente;
    private List<Producto> productos;
    private String estado; // Ej: "CREADO", "PAGADO", "ENVIADO"

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.productos = new ArrayList<>();
        this.estado = "CREADO";
        notificarCambioEstado();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getEstado() {
        return estado;
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
    }

    public void setEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarCambioEstado();
    }

    private void notificarCambioEstado() {
        if (cliente != null) {
            cliente.notificar("El pedido cambió de estado a: " + estado);
        }
    }

    @Override
    public double calcularTotal() {
        double total = 0.0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        return "Pedido de " + cliente.getNombre() +
                " | Estado: " + estado +
                " | Total: $" + calcularTotal();
    }
}

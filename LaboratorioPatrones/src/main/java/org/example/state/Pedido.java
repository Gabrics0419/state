package org.example.state;

import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private EstadoPedido estado;
    private List<String> productos;
    private String numeroPedido;

    public Pedido(String numeroPedido) {
        this.numeroPedido = numeroPedido;
        this.productos = new ArrayList<>();
        this.estado = new EstadoCarrito(); // Estado inicial siempre es Carrito
        System.out.println("=== Pedido #" + numeroPedido + " creado en estado CARRITO ===");
    }

    public void agregarProducto(String producto) {
        estado.agregarProducto(this, producto);
    }

    public void cancelarPedido() {
        estado.cancelarPedido(this);
    }

    public void despachar() {
        estado.despachar(this);
    }

    public void pagar() {
        if (estado instanceof EstadoCarrito) {
            if (productos.isEmpty()) {
                System.out.println("[CARRITO] No puedes pagar un carrito vacío.");
            } else {
                System.out.println("[CARRITO] Pago procesado. Cambiando a estado PAGADO.");
                this.estado = new EstadoPagado();
            }
        } else {
            System.out.println("No se puede procesar el pago en el estado actual.");
        }
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public List<String> getProductos() {
        return productos;
    }

    public String getNumeroPedido() {
        return numeroPedido;
    }

    public void mostrarProductos() {
        System.out.println("Productos en pedido #" + numeroPedido + ": " + productos);
    }
}

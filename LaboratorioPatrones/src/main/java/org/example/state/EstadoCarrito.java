package org.example.state;

public class EstadoCarrito implements EstadoPedido {

    @Override
    public void agregarProducto(Pedido pedido, String producto) {
        pedido.getProductos().add(producto);
        System.out.println("[CARRITO] Producto agregado: " + producto);
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        pedido.getProductos().clear();
        System.out.println("[CARRITO] Pedido cancelado. El carrito fue vaciado.");
    }

    @Override
    public void despachar(Pedido pedido) {
        System.out.println("[CARRITO] Primero debes pagar el pedido antes de despacharlo.");
    }
}

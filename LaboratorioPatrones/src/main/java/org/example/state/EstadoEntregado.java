package org.example.state;

public class EstadoEntregado implements EstadoPedido {

    @Override
    public void agregarProducto(Pedido pedido, String producto) {
        System.out.println("[ENTREGADO] No se pueden agregar productos. El pedido ya fue entregado.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        System.out.println("[ENTREGADO] No se puede cancelar. El pedido ya fue entregado.");
    }

    @Override
    public void despachar(Pedido pedido) {
        System.out.println("[ENTREGADO] El pedido ya fue entregado anteriormente.");
    }
}

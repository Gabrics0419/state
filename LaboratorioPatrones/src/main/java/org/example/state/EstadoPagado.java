package org.example.state;

public class EstadoPagado implements EstadoPedido {

    @Override
    public void agregarProducto(Pedido pedido, String producto) {
        System.out.println("[PAGADO] No se pueden agregar productos. El pedido ya fue pagado.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        System.out.println("[PAGADO] Pedido cancelado. Se procesará el reembolso.");
        pedido.setEstado(new EstadoCarrito());
    }

    @Override
    public void despachar(Pedido pedido) {
        System.out.println("[PAGADO] Pedido despachado. Cambiando a estado ENVIADO.");
        pedido.setEstado(new EstadoEnviado());
    }
}

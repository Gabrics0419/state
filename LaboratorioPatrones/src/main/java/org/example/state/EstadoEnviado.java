package org.example.state;

public class EstadoEnviado implements EstadoPedido {

    @Override
    public void agregarProducto(Pedido pedido, String producto) {
        System.out.println("[ENVIADO] No se pueden agregar productos. El pedido ya fue enviado.");
    }

    @Override
    public void cancelarPedido(Pedido pedido) {
        System.out.println("[ENVIADO] No se puede cancelar. El pedido ya está en camino.");
    }

    @Override
    public void despachar(Pedido pedido) {
        System.out.println("[ENVIADO] Pedido entregado al cliente. Cambiando a estado ENTREGADO.");
        pedido.setEstado(new EstadoEntregado());
    }
}

package org.example.state;

public class Main {
    public static void main(String[] args) {

        System.out.println("\n============================================");
        System.out.println("  PATRÓN STATE -- CICLO DE VIDA DEL PEDIDO");
        System.out.println("============================================\n");

        Pedido pedido = new Pedido("001");
        System.out.println();

        System.out.println("--- Acciones en estado CARRITO ---");
        pedido.agregarProducto("Laptop HP");
        pedido.agregarProducto("Mouse Inalámbrico");
        pedido.mostrarProductos();
        pedido.despachar(); // No permitido: debe pagar primero
        System.out.println();

        pedido.pagar();
        System.out.println();

        System.out.println("--- Acciones en estado PAGADO ---");
        pedido.agregarProducto("Teclado"); // No permitido
        pedido.mostrarProductos();
        pedido.despachar(); // Válido: pasa a ENVIADO
        System.out.println();

        System.out.println("--- Acciones en estado ENVIADO ---");
        pedido.agregarProducto("Monitor"); // No permitido
        pedido.cancelarPedido();           // No permitido
        pedido.despachar();                // Válido: pasa a ENTREGADO
        System.out.println();

        System.out.println("--- Acciones en estado ENTREGADO ---");
        pedido.agregarProducto("Audífonos"); // No permitido
        pedido.cancelarPedido();             // No permitido
        pedido.despachar();                  // No permitido

        System.out.println("\n============================================");
        System.out.println("                   FIN");
        System.out.println("============================================");
    }
}

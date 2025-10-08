package ocultamiento;

public class Ocultamiento {
    // Clase de pedido que expone demasiados detalles
    public static class Pedido {
        public double subtotal;
        public double impuesto;
        public double descuento;

        public double calcularTotal() {
            return subtotal + impuesto - descuento;
        }
    }

    public static void main(String[] args) {
        // Código cliente que depende de detalles internos
        Pedido pedido = new Pedido();
        pedido.subtotal = 100;
        pedido.impuesto = pedido.subtotal * 0.16;   // Lógica externa
        pedido.descuento = 10;                      // Asignado manualmente
        System.out.println("Total: " + pedido.calcularTotal());
    }
}

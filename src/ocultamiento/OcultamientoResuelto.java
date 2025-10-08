package ocultamiento;

public class OcultamientoResuelto {

    public static class Pedido {
        private double subtotal;
        private static final double IVA = 0.16;

        public Pedido(double subtotal) {
            this.subtotal = subtotal;
        }

        // Interfaz pública: expone el "qué"
        public double calcularTotal() {
            double impuesto = calcularImpuesto();
            double descuento = calcularDescuento();
            return subtotal + impuesto - descuento;
        }

        // Detalles internos: el "cómo" está oculto
        private double calcularImpuesto() {
            return subtotal * IVA;
        }

        private double calcularDescuento() {
            // Supongamos que el descuento depende del monto
            return subtotal > 200 ? 20 : 10;
        }
    }

    public static void main(String[] args) {
        // Código cliente
        Pedido pedido = new Pedido(150);
        System.out.println("Total: " + pedido.calcularTotal());
    }
}

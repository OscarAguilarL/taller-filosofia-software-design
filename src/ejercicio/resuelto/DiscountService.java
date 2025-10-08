package ejercicio.resuelto;

public class DiscountService {
    /**
     * Aplica descuentos según la cantidad.
     * La lógica de descuentos se aísla aquí porque puede cambiar
     * independientemente del resto del sistema.
     */
    public double applyDiscount(double total, int quantity) {
        if (quantity > 10) {
            return total * 0.9; // 10% descuento
        }
        return total;
    }
}

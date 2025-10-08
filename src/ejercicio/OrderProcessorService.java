package ejercicio;

public class OrderProcessorService {
    public void processOrder(String productId, int quantity) {
        // Validar stock
        int stock = Database.getStock(productId);
        if (stock >= quantity) {
            // Descontar stock
            Database.updateStock(productId, stock - quantity);

            // Calcular precio total
            double price = Database.getPrice(productId);
            double total = price * quantity;

            // Aplicar descuento si aplica
            if (quantity > 10) {
                total = total * 0.9; // 10% descuento
            }

            // Guardar orden
            Database.saveOrder(productId, quantity, total);

            System.out.println("Orden procesada con total: $" + total);
        } else {
            System.out.println("Stock insuficiente para el producto: " + productId);
        }
    }
}

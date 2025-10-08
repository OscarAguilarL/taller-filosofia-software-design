package ejercicio.resuelto;

import ejercicio.Database;

public class OrderRepository {
    public void save(String productId, int quantity, double total) {
        Database.saveOrder(productId, quantity, total);
    }
}

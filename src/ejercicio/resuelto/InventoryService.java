package ejercicio.resuelto;

import ejercicio.Database;

public class InventoryService {
    public boolean hasStock(String productId, int quantity) {
        return Database.getStock(productId) >= quantity;
    }

    public void reduceStock(String productId, int quantity) {
        int stock = Database.getStock(productId);
        Database.updateStock(productId, stock - quantity);
    }

    public double getPrice(String productId) {
        return Database.getPrice(productId);
    }
}

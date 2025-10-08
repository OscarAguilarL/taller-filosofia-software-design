package ejercicio;

import java.util.ArrayList;
import java.util.List;

public class Database {
    static List<Product> products = new ArrayList<>();
    static List<Order> orders = new ArrayList<>();

    public static void addProduct(Product p) {
        products.add(p);
    }

    public static int getStock(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                return p.getStock();
            }
        }
        return 0;
    }

    public static void updateStock(String id, int newStock) {
        for (Product p : products) {
            if (p.getId().equals(id)) {
                p.setStock(newStock);
            }
        }
    }

    public static double getPrice(String id) {
        for (Product p : products) {
            if (p.getId().equals(id)) return p.getPrice();
        }
        return 0;
    }

    public static void saveOrder(String id, int quantity, double total) {
        orders.add(new Order(id, quantity, total));
    }
}

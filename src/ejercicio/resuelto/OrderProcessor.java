package ejercicio.resuelto;

public class OrderProcessor {
    private final DiscountService discountService;
    private final InventoryService inventoryService;
    private final OrderRepository orderRepository;

    public OrderProcessor(DiscountService discountService,
                          InventoryService inventoryService,
                          OrderRepository orderRepository) {
        this.discountService = discountService;
        this.inventoryService = inventoryService;
        this.orderRepository = orderRepository;
    }

    /**
     * Procesa una orden de compra.
     * Se asume que la política de descuentos y la gestión de inventario
     * pueden cambiar en el futuro, por eso se delega en otros módulos.
     */
    public void processOrder(String productId, int quantity) {
        if (!inventoryService.hasStock(productId, quantity)) {
            System.out.println("Stock insuficiente para el producto: " + productId);
            return;
        }

        double total = calculateTotal(productId, quantity);
        inventoryService.reduceStock(productId, quantity);
        orderRepository.save(productId, quantity, total);

        System.out.println("Orden procesada con total: $" + total);
    }

    private double calculateTotal(String productId, int quantity) {
        double basePrice = inventoryService.getPrice(productId);
        return discountService.applyDiscount(basePrice * quantity, quantity);
    }
}
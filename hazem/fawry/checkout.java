package hazem.fawry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class checkout {
    private static final double ShippingFeePerKG = 30.0;

    public static void process(customer customer, cart cart) {
        if (cart.IsEmpty()) {
            System.out.println(" Cart is empty, cannot process.");
            return;
        }

        double subtotal = 0;
        List<ShippableItem> itemsToShip = new ArrayList<>();

        for (Map.Entry<product, Integer> entry : cart.getItems().entrySet()) {
            product product = entry.getKey();
            int quantity = entry.getValue();

            if (product.getQuantity() < quantity) {
                System.out.println("Not enough product: " + product.getName());
                return;
            }

            if (product.IsExpire()) {
                System.out.println("Expired product: " + product.getName());
                return;
            }

            subtotal += product.getPrice() * quantity;

            if (product.IsShippable() && product instanceof ShippableItem) {
                for (int i = 0; i < quantity; i++) {
                    itemsToShip.add((ShippableItem) product);
                }
            }
        }


        double totalWeight = 0;
        for (ShippableItem item : itemsToShip) {
            totalWeight += item.getWeight();
        }

        double shippingFee = totalWeight > 0 ? ShippingFeePerKG : 0;
        double totalAmount = subtotal + shippingFee;


        if (customer.getBalance() < totalAmount) {
            System.out.println(" Not enough balance.");
            return;
        }


        customer.deductBalance(totalAmount);
        for (Map.Entry<product, Integer> entry : cart.getItems().entrySet()) {
            entry.getKey().reduceQuantity(entry.getValue());
        }

        if (!itemsToShip.isEmpty()) {
            System.out.println("** Shipment notice **");
            Map<String, Integer> shippedMap = new HashMap<>();
            for (ShippableItem item : itemsToShip) {
                shippedMap.put(item.getName(), shippedMap.getOrDefault(item.getName(), 0) + 1);
            }

            for (Map.Entry<String, Integer> entry : shippedMap.entrySet()) {
                System.out.println(entry.getValue() + "x " + entry.getKey());
            }

            System.out.printf("Total package weight: %.2f kg\n\n", totalWeight);
        }

        System.out.println("** Checkout receipt **");
        for (Map.Entry<product, Integer> entry : cart.getItems().entrySet()) {
            product product = entry.getKey();
            int qty = entry.getValue();
            System.out.printf("%dx %-12s %.2f\n", qty, product.getName(), product.getPrice() * qty);
        }

        System.out.println("-----------------------------");
        System.out.printf("Subtotal         %.2f\n", subtotal);
        System.out.printf("Shipping         %.2f\n", shippingFee);
        System.out.printf("Amount           %.2f\n", totalAmount);
        System.out.printf("Remaining Balance: %.2f\n", customer.getBalance());


        cart.clear();
    }
}

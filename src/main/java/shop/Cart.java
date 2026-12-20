package shop;

import java.util.LinkedHashMap;
import java.util.Map;

public class Cart {

    private static final Map<String, Integer> CATALOGUE = Map.of(
            "Pen", 2,
            "Notebook", 5,
            "Backpack", 40,
            "Headphones", 60
    );

    private static final int MAX_QUANTITY_PER_ITEM = 10;
    private static final int FLAT_SHIPPING_FEE = 5;
    private static final int FREE_SHIPPING_THRESHOLD = 50;

    private final Map<String, Integer> items = new LinkedHashMap<>();
    private String appliedDiscountCode;

    public void addItem(String name, int quantity) {
        if (quantity < 1) {
            throw new IllegalArgumentException("Quantity must be at least 1");
        }

        int currentQuantity = items.getOrDefault(name, 0);
        int newQuantity = currentQuantity + quantity;

        if (newQuantity > MAX_QUANTITY_PER_ITEM) {
            throw new IllegalArgumentException(
                    "Cannot have more than " + MAX_QUANTITY_PER_ITEM + " of " + name);
        }

        items.put(name, newQuantity);
    }

    public void removeItem(String name) {
        items.remove(name);
    }

    public boolean hasItem(String name) {
        return items.containsKey(name);
    }

    public int getQuantity(String name) {
        return items.getOrDefault(name, 0);
    }

    public int getSubtotal() {
        int subtotal = 0;
        for (Map.Entry<String, Integer> entry : items.entrySet()) {
            int price = CATALOGUE.getOrDefault(entry.getKey(), 0);
            subtotal += price * entry.getValue();
        }
        return subtotal;
    }

    public void applyDiscountCode(String code) {
        if (!code.equals("SAVE10") && !code.equals("SAVE20")) {
            throw new IllegalArgumentException("Invalid code");
        }
        this.appliedDiscountCode = code;
    }

    public int getDiscountedSubtotal() {
        int subtotal = getSubtotal();

        if ("SAVE10".equals(appliedDiscountCode)) {
            return (int) Math.round(subtotal * 0.90);
        }

        if ("SAVE20".equals(appliedDiscountCode) && subtotal >= 100) {
            return (int) Math.round(subtotal * 0.80);
        }

        return subtotal;
    }

    public int getShippingFee() {
        return getDiscountedSubtotal() >= FREE_SHIPPING_THRESHOLD ? 0 : FLAT_SHIPPING_FEE;
    }
}
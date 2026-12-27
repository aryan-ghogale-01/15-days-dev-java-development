package model;

import java.math.BigDecimal;

/** A single line of the current order. */
public class OrderItem {
    private final MenuItem item;
    private final int quantity;

    public OrderItem(MenuItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal subtotal() {
        return item.getPrice().multiply(BigDecimal.valueOf(quantity));
    }
}

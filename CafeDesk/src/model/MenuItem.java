package model;

import java.math.BigDecimal;

/** One priced entry on the cafe menu. */
public class MenuItem {
    private final int id;
    private final String name;
    private final String category;
    private final BigDecimal price;
    private final boolean available;

    public MenuItem(int id, String name, String category, BigDecimal price, boolean available) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public boolean getAvailable() {
        return available;
    }

}

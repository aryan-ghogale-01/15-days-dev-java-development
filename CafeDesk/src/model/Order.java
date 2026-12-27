package model;

import java.math.BigDecimal;
import java.util.ArrayList;

/** One customer order, editable until billed. */
public class Order {
    private final int id;
    private final ArrayList<OrderItem> lines;
    private String status;

    public Order(int id, ArrayList<OrderItem> lines, String status) {
        this.id = id;
        this.lines = lines;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public int size() {
        return lines.size();
    }

    public void add(OrderItem line) {
        lines.add(line);
    }

    public void remove(int position) {
        lines.remove(position - 1);
    }

    public OrderItem line(int position) {
        return lines.get(position - 1);
    }

    public BigDecimal total() {
        BigDecimal sum = BigDecimal.ZERO;
        for (OrderItem line : lines) sum = sum.add(line.subtotal());
        return sum;
    }

    public void bill() {
        status = "BILLED";
    }
}

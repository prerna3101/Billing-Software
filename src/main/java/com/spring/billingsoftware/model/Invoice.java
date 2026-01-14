package com.spring.billingsoftware.model;

import java.util.List;

public class Invoice {
    private int id;
    private int customerId;
    private double totalAmount;
    private List<InvoiceItem> items;

    public Invoice() {}

    // getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    public List<InvoiceItem> getItems() { return items; }
    public void setItems(List<InvoiceItem> items) { this.items = items; }
}
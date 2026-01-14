package com.spring.billingsoftware.dto;

import com.spring.billingsoftware.model.Customer;
import com.spring.billingsoftware.model.InvoiceItem;
import java.util.List;

public class InvoiceRequestDTO {
    private Customer customer;
    private List<InvoiceItem> items;
    private double discount;

    public InvoiceRequestDTO() {}

    // getters and setters
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public List<InvoiceItem> getItems() { return items; }
    public void setItems(List<InvoiceItem> items) { this.items = items; }

    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
}
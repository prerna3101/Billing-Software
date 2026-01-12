package com.spring.billingsoftware.dto;

import com.spring.billingsoftware.model.Customer;
import com.spring.billingsoftware.model.InvoiceItem;

import java.util.List;

public class InvoiceResponseDTO {
    private Customer customer;
    private List<InvoiceItem> items;
    private int discount;

    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<InvoiceItem> getItems() {
        return items;
    }
    public void setItems(List<InvoiceItem> items) {
        this.items = items;
    }

    public int getDiscount() {
        return discount;
    }
    public void setDiscount(int discount) {
        this.discount = discount;
    }
}
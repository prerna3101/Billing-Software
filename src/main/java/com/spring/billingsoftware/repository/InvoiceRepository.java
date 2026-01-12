package com.spring.billingsoftware.repository;

import com.spring.billingsoftware.model.Invoice;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class InvoiceRepository {
    private final List<Invoice> list = new ArrayList<>();
    private int nextId = 1;

    public Invoice save(Invoice invoice) {
        invoice.setId(nextId++);
        list.add(invoice);
        return invoice;
    }

    public List<Invoice> findAll() {
        return list;
    }

    public Invoice findById(int id) {
        return list.stream().filter(i -> i.getId() == id).findFirst().orElse(null);
    }

    public boolean deleteById(int id) {
        return list.removeIf(i -> i.getId() == id);
    }
}
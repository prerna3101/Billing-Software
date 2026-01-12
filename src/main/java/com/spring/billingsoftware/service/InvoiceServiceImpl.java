package com.spring.billingsoftware.service;

import com.spring.billingsoftware.model.Invoice;
import com.spring.billingsoftware.model.InvoiceItem;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    @Override
    public Invoice createInvoice(int customerId, List<InvoiceItem> items, double discount) {
        return null;
    }

    @Override
    public List<Invoice> getAllInvoices() {
        return List.of();
    }

    @Override
    public Invoice getInvoiceById(int id) {
        return null;
    }

    @Override
    public List<Invoice> getInvoicesByCustomer(int customerId) {
        return List.of();
    }
}
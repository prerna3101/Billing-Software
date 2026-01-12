package com.spring.billingsoftware.service;

import com.spring.billingsoftware.model.Invoice;
import com.spring.billingsoftware.model.InvoiceItem;

import java.util.List;


public interface InvoiceService {
    Invoice createInvoice(int customerId, List<InvoiceItem> items, double discount);

    List<Invoice> getAllInvoices();

    Invoice getInvoiceById(int id);

    List<Invoice> getInvoicesByCustomer(int customerId);
}
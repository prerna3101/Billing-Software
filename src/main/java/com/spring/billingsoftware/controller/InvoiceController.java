package com.spring.billingsoftware.controller;

import com.spring.billingsoftware.dto.InvoiceRequestDTO;
import com.spring.billingsoftware.model.Invoice;
import com.spring.billingsoftware.service.InvoiceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    private final InvoiceService service;

    public InvoiceController(InvoiceService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Invoice> generateInvoice(@RequestBody InvoiceRequestDTO invoiceRequestDTO) {
        try {
            Invoice invoice = service.createInvoice(
                    invoiceRequestDTO.getCustomer().getId(),
                    invoiceRequestDTO.getItems(),
                    invoiceRequestDTO.getDiscount()
            );
            return ResponseEntity.ok(invoice);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllInvoices() {

        return ResponseEntity.ok(service.getAllInvoices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable int id) {
        Invoice invoice = service.getInvoiceById(id);
        return invoice != null ? ResponseEntity.ok(invoice) : ResponseEntity.notFound().build();
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getInvoicesByCustomer(@PathVariable int customerId) {
        return ResponseEntity.ok(service.getInvoicesByCustomer(customerId));
    }
}
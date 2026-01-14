package com.spring.billingsoftware.repository;

import com.spring.billingsoftware.model.Invoice;
import com.spring.billingsoftware.model.InvoiceItem;
import com.spring.billingsoftware.model.Product;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InvoiceRepository {

    private final JdbcTemplate jdbcTemplate;

    public InvoiceRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveInvoice(Invoice invoice) {
        String sql = "INSERT INTO invoice (id, customer_id, total_amount) VALUES (?,?,?)";
        return jdbcTemplate.update(sql,
                invoice.getId(),
                invoice.getCustomerId(),
                invoice.getTotalAmount());
    }

    public int saveInvoiceItem(InvoiceItem item, int invoiceId) {
        String sql = "INSERT INTO invoice_item (id, invoice_id, product_id, quantity, price, tax_amount, total) " +
                "VALUES (?,?,?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                item.getId(),
                invoiceId,
                item.getProduct().getId(),
                item.getQuantity(),
                item.getPrice(),
                item.getTaxAmount(),
                item.getTotal());
    }

    public List<Invoice> findAllInvoices() {
        String sql = "SELECT * FROM invoice";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Invoice inv = new Invoice();
            inv.setId(rs.getInt("id"));
            inv.setCustomerId(rs.getInt("customer_id"));
            inv.setTotalAmount(rs.getDouble("total_amount"));
            return inv;
        });
    }

    public List<InvoiceItem> findItemsByInvoiceId(int invoiceId) {
        String sql = "SELECT * FROM invoice_item WHERE invoice_id=?";
        return jdbcTemplate.query(sql, new Object[]{invoiceId}, (rs, rowNum) -> {
            Product product = new Product();
            product.setId(rs.getInt("product_id"));

            InvoiceItem item = new InvoiceItem(
                    rs.getInt("id"),
                    product,
                    rs.getInt("quantity")
            );
            item.setPrice(rs.getDouble("price"));
            item.setTaxAmount(rs.getDouble("tax_amount"));
            item.setTotal(rs.getDouble("total"));
            return item;
        });
    }
}
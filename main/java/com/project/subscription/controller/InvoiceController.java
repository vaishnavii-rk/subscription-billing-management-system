package com.project.subscription.controller;

import com.project.subscription.entity.Invoice;
import com.project.subscription.entity.Subscription;
import com.project.subscription.repository.InvoiceRepository;
import com.project.subscription.repository.SubscriptionRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/invoices")
public class InvoiceController {

    @Autowired
    private InvoiceRepository invoiceRepository;

    @Autowired
    private SubscriptionRepository subscriptionRepository;

    // ✅ CREATE INVOICE (WITH SUBSCRIPTION)
    @PostMapping
    public Invoice createInvoice(@RequestBody Invoice invoice) {
        return invoiceRepository.save(invoice);
    }
    // ✅ GET ALL INVOICES
    @GetMapping
    public List<Invoice> getAllInvoices() {
        return invoiceRepository.findAll();
    }
}
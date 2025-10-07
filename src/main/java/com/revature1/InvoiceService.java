package com.revature1;

import org.springframework.stereotype.Component;

@Component
public class InvoiceService {

    public void createInvoice(String bookTitle, double amount) {
        System.out.println("Invoice created for book: " + bookTitle + " | Amount: $" + amount);
    }
}
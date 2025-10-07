package com.revature1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookService {

     PaymentService paymentService;
     InvoiceService invoiceService;

    @Autowired
    public BookService(PaymentService paymentService, InvoiceService invoiceService) {
        this.paymentService =paymentService;
        this.invoiceService =invoiceService;
    }
  
    public void buyBook(String title, double price) {
        System.out.println("Processing order for: " + title);
        paymentService.makePayment(price);
        invoiceService.createInvoice(title, price);
    }
}
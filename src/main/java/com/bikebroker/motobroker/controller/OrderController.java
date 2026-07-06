package com.bikebroker.motobroker.controller;

import com.bikebroker.motobroker.service.InvoiceCalculator;
import com.bikebroker.motobroker.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final ObjectProvider<InvoiceCalculator> invoiceCalculatorProvider;

    @GetMapping("/test-prototype")
    public String testPrototype() {
        InvoiceCalculator calc1 = invoiceCalculatorProvider.getObject();
        InvoiceCalculator calc2 = invoiceCalculatorProvider.getObject();

        return "Prototype Test Result:\n" +
               "Calc 1 Memory ID: " + System.identityHashCode(calc1) + "\n" +
               "Calc 2 Memory ID: " + System.identityHashCode(calc2) + "\n" +
               "Are they different? " + (System.identityHashCode(calc1) != System.identityHashCode(calc2));
    }

    @PostMapping("/unsafe")
    public String orderUnsafe(@RequestParam String partCode, @RequestParam double price) {
        return orderService.placeOrderUnsafe(partCode, price);
    }

    @PostMapping("/safe")
    public String orderSafe(@RequestParam String partCode, @RequestParam double price) {
        return orderService.placeOrderSafe(partCode, price);
    }
}

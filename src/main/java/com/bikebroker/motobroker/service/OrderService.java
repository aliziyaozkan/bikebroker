package com.bikebroker.motobroker.service;

import com.bikebroker.motobroker.client.BajajClient;
import com.bikebroker.motobroker.trace.ExecutionTrace;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final BajajClient bajajClient;
    private final ObjectProvider<InvoiceCalculator> invoiceCalculatorProvider;
    private final ExecutionTrace executionTrace;

    private double temporaryPrice;

    public String placeOrderUnsafe(String partCode, double price) {
        System.out.println("⚠️ [UNSAFE] Request started by thread: " + Thread.currentThread().getName());
        this.temporaryPrice = price;

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String partInfo = bajajClient.fetchSparePart(partCode);

        return "UNSAFE ORDER RESULT -> Part: " + partInfo +
               " | Charged Price: $" + this.temporaryPrice +
               " | Request ID: " + executionTrace.getRequestId() +
               " | Elapsed Time: " + executionTrace.getElapsedMillis() + "ms";
    }

    public String placeOrderSafe(String partCode, double price) {
        System.out.println("🛡️ [SAFE] Request started by thread: " + Thread.currentThread().getName());

        InvoiceCalculator calculator = invoiceCalculatorProvider.getObject();
        double finalPrice = calculator.calculateTotal(price);
        String partInfo = bajajClient.fetchSparePart(partCode);

        return "SAFE ORDER RESULT -> Part: " + partInfo +
               " | Base Price: $" + price +
               " | Final Price (with Tax/Shipping): $" + finalPrice +
               " | Request ID: " + executionTrace.getRequestId() +
               " | Elapsed Time: " + executionTrace.getElapsedMillis() + "ms";
    }
}

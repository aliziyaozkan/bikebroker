package com.bikebroker.motobroker.service;

import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class InvoiceCalculator {

    private final double taxRate = 0.40;
    private final double customsDuty = 0.05;
    private final double shippingCost = 12.0;

    public InvoiceCalculator() {
        System.out.println("⚡ [PROTOTYPE] New InvoiceCalculator instance created! Memory ID: " + System.identityHashCode(this));
    }

    public double calculateTotal(double basePrice) {
        double tax = basePrice * taxRate;
        double customs = basePrice * customsDuty;
        return basePrice + tax + customs + shippingCost;
    }
}

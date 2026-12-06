package com.doaatawfik.service.impl;

import com.doaatawfik.service.InventoryService;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;


@Service
@Primary
public class InventoryServiceSecondImp implements InventoryService {
    @Override
    public int checkStock(String sku) {
        System.out.println("Second impl: Stock for sku: " + sku);
        return 0;
    }

    @Override
    public void reserveStock(String sku, int qty) throws IllegalStateException {
        if (qty > 100) {
            throw new IllegalStateException("Stock is not available");
        }
        System.out.println("Second impl: Reserving stock for sku: " + sku + " qty: " + qty);
    }
}

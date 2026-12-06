package com.doaatawfik.service.impl;

import com.doaatawfik.service.InventoryService;
import org.springframework.stereotype.Service;

@Service
public class InventoryServiceImpl implements InventoryService {
    @Override
    public int checkStock(String sku) {
        System.out.println("Checking stock for sku: " + sku);
        return 0;
    }

    @Override
    public void reserveStock(String sku, int qty) throws IllegalStateException {
        if (qty > 100) {
            throw new IllegalStateException("Stock is not available");
        }
        System.out.println("Reserving stock for sku: " + sku + " qty: " + qty);
    }
}

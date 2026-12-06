package com.doaatawfik.service.impl;

import com.doaatawfik.annotation.Cacheable;
import com.doaatawfik.model.Order;
import com.doaatawfik.service.OrderService;
import org.springframework.stereotype.Service;

@Service
public class OrderServiceImpl implements OrderService {


    @Cacheable
    @Override
    public Order getOrder(String id) {
        System.out.println("Calling DB to get order: " + id);
        return new Order(id, "order_" + id);
    }

    @Override
    public void processOrder(String id) {
        System.out.println("Processing order: " + id);
    }
}

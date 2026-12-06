package com.doaatawfik.service;

import com.doaatawfik.model.Order;

public interface OrderService {

    Order getOrder(String id);

    void processOrder(String id);

}

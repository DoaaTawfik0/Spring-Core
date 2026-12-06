package com.doaatawfik;

import com.doaatawfik.advice.AfterReturnAdvice;
import com.doaatawfik.advice.AroundAdvice;
import com.doaatawfik.advice.BeforeAdvice;
import com.doaatawfik.advice.ThrowAdvice;
import com.doaatawfik.service.InventoryService;
import com.doaatawfik.service.service.impl.InventoryServiceImpl;
import org.springframework.aop.framework.ProxyFactory;

public class Main {
    static void main() {


        InventoryService target = new InventoryServiceImpl();

        ProxyFactory factory = new ProxyFactory(target);

//        factory.addAdvice(new BeforeAdvice());
//        factory.addAdvice(new AfterReturnAdvice());
//        factory.addAdvice(new AroundAdvice());
        factory.addAdvice(new ThrowAdvice());

        InventoryService proxy = (InventoryService) factory.getProxy();
        proxy.checkStock("123");
        proxy.reserveStock("123", 10);

    }
}

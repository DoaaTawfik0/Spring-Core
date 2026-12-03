package com.doaatawfik.utility;

import org.springframework.beans.factory.BeanNameAware;

public class StudentUtility implements BeanNameAware {
    @Override
    public void setBeanName(String name) {
        System.out.println("utility_bean_name: " + name);
    }
}

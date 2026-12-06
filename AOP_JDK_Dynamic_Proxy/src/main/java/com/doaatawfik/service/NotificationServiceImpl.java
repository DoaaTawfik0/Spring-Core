package com.doaatawfik.service;

import com.doaatawfik.service.interfaces.NotificationService;

public class NotificationServiceImpl implements NotificationService {
    @Override
    public void sendEmail(String to, String message) {
        System.out.println("Sending email to " + to + " with message: " + message);
    }

    @Override
    public void sendSms(String to, String message) {
        System.out.println("Sending sms to " + to + " with message: " + message);
    }
}

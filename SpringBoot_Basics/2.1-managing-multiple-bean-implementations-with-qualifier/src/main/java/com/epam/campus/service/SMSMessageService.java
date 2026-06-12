package com.epam.campus.service;

import org.springframework.stereotype.Component;

@Component("smsService")
public class SMSMessageService implements MessageService {

    @Override
    public void sendMessage(String message) {
      System.out.println("Sending SMS: "+message);
    }
}

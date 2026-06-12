package com.epam.campus.service;

import org.springframework.stereotype.Component;


@Component("emailService")
public class EmailMessageService implements MessageService{
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending EMAIL: "+message);
    }
}

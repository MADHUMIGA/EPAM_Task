package com.epam.campus.controller;

import com.epam.campus.service.MessageService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
public class MessageController {
    private final MessageService messageService;

    public MessageController(@Qualifier("emailService") MessageService messageService) {
        this.messageService = messageService;
    }

    public void processMessage(String message){
        messageService.sendMessage(message);
    }
}

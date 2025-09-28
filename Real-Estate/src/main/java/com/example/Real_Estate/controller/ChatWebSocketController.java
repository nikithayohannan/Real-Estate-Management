package com.example.Real_Estate.controller;

import com.example.Real_Estate.dto.ChatDto;
import com.example.Real_Estate.model.ChatMessage;
import com.example.Real_Estate.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.security.Principal;

@Controller
public class ChatWebSocketController {
    @Autowired private ChatService chatService;
    @Autowired private SimpMessagingTemplate messaging;

    @MessageMapping("/chat/send")
    public void sendWs(ChatDto dto, Principal principal) {
        ChatMessage saved = chatService.save(
                dto.getRecipientId(),
                principal.getName(),
                dto.getContent()
        );
        messaging.convertAndSendToUser(
                dto.getRecipientUsername(),
                "/queue/messages",
                saved
        );
    }
}



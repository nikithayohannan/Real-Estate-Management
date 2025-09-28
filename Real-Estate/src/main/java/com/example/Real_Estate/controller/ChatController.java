package com.example.Real_Estate.controller;

import com.example.Real_Estate.dto.ChatDto;
import com.example.Real_Estate.model.ChatMessage;
import com.example.Real_Estate.model.User;
import com.example.Real_Estate.service.ChatService;
import com.example.Real_Estate.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/chat")
@PreAuthorize("isAuthenticated()")
public class ChatController {

    @Autowired private ChatService chatService;
    @Autowired private UserService userService;

    @PostMapping("/send")
    public ResponseEntity<ChatMessage> sendRest(@RequestBody ChatDto dto, Authentication auth) {
        User sender = userService.findByUsername(auth.getName()).orElseThrow();
        User recipient = userService.findById(dto.getRecipientId()).orElseThrow();
        ChatMessage msg = new ChatMessage();
        msg.setSender(sender);
        msg.setRecipient(recipient);
        msg.setContent(dto.getContent());

        return ResponseEntity.ok(chatService.save(msg));
    }

    @GetMapping("/history/{userId}")
    public List<ChatMessage> history(@PathVariable Long userId, Authentication auth) {
        User me = userService.findByUsername(auth.getName()).orElseThrow();
        return chatService.getChatBetween(me.getId(), userId);
    }
}



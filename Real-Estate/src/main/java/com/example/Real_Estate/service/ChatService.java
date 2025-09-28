package com.example.Real_Estate.service;

import com.example.Real_Estate.model.ChatMessage;
import com.example.Real_Estate.model.User;
import com.example.Real_Estate.repository.ChatMessageRepository;
import com.example.Real_Estate.repository.UserRepository;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatService {
    private final ChatMessageRepository chatRepo;
    private final UserRepository userRepo;

    public ChatService(ChatMessageRepository chatRepo, UserRepository userRepo) {
        this.chatRepo = chatRepo;
        this.userRepo = userRepo;
    }

    // Save via REST controller
    public ChatMessage save(ChatMessage msg) {
        return chatRepo.save(msg);
    }

    // Retrieve conversation between two users
    public List<ChatMessage> getChatBetween(Long u1, Long u2) {
        return chatRepo.findChatBetween(u1, u2);
    }

    // Save via WebSocket controller (using recipientId & senderUsername)
    public ChatMessage save(Long recipientId, String senderUsername, String content) {
        User sender = userRepo.findByUsername(senderUsername)
                .orElseThrow(() -> new UsernameNotFoundException("Sender not found: " + senderUsername));
        User recipient = userRepo.findById(recipientId)
                .orElseThrow(() -> new UsernameNotFoundException("Recipient not found: " + recipientId));

        ChatMessage msg = new ChatMessage();
        msg.setSender(sender);
        msg.setRecipient(recipient);
        msg.setContent(content);
        return chatRepo.save(msg);
    }
}





package com.example.Real_Estate.repository;

import com.example.Real_Estate.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    @Query("SELECT m FROM ChatMessage m WHERE " +
            "(m.sender.id = :u1 AND m.recipient.id = :u2) OR " +
            "(m.sender.id = :u2 AND m.recipient.id = :u1) " +
            "ORDER BY m.timestamp")
    List<ChatMessage> findChatBetween(Long u1, Long u2);
}

package com.example.Real_Estate.dto;

public class ChatDto {
    private Long recipientId;
    private String recipientUsername;
    private String content;
    // getters + setters


    public ChatDto() {}

    public ChatDto(Long recipientId, String recipientUsername, String content) {
        this.recipientId = recipientId;
        this.recipientUsername = recipientUsername;
        this.content = content;
    }

    public Long getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Long recipientId) {
        this.recipientId = recipientId;
    }

    public String getRecipientUsername() {
        return recipientUsername;
    }

    public void setRecipientUsername(String recipientUsername) {
        this.recipientUsername = recipientUsername;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}

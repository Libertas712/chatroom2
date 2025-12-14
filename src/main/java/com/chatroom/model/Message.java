package com.chatroom.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Message implements Serializable {
    private String username;
    private String content;
    private LocalDateTime timestamp;
    private String receiver; // 新增：接收者，null表示群聊

    // 群聊消息构造器
    public Message(String username, String content) {
        this(username, content, null);
    }

    // 私聊消息构造器
    public Message(String username, String content, String receiver) {
        this.username = username;
        this.content = content;
        this.timestamp = LocalDateTime.now();
        this.receiver = receiver;
    }

    // 原有getter/setter...
    public String getUsername() { return username; }
    public String getContent() { return content; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getReceiver() { return receiver; } // 新增

    public void setUsername(String username) { this.username = username; }
    public void setContent(String content) { this.content = content; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public void setReceiver(String receiver) { this.receiver = receiver; } // 新增

    // 判断是否是私聊消息
    public boolean isPrivate() {
        return receiver != null && !receiver.trim().isEmpty();
    }
}
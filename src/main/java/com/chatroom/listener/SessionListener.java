package com.chatroom.listener;

import com.chatroom.model.Message;
import com.chatroom.model.User;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebListener;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import java.util.List;

@WebListener
public class SessionListener implements HttpSessionListener {
    
    @Override
    public void sessionCreated(HttpSessionEvent se) {
        // Session创建时触发（用户登录）
        System.out.println("Session创建: " + se.getSession().getId());
    }
    
    @Override
    public void sessionDestroyed(HttpSessionEvent se) {
        // Session销毁时触发（用户退出或超时）
        ServletContext context = se.getSession().getServletContext();
        User user = (User) se.getSession().getAttribute("user");
        
        if (user != null) {
            // 1. 从在线用户列表移除
            List<User> onlineUsers = (List<User>) context.getAttribute("onlineUsers");
            if (onlineUsers != null) {
                onlineUsers.removeIf(u -> u.getUsername().equals(user.getUsername()));
            }
            
            // 2. 发送退出通知消息
            List<Message> messages = (List<Message>) context.getAttribute("messages");
            if (messages != null) {
                messages.add(new Message("系统通知", "用户 " + user.getUsername() + " 离开了聊天室"));
            }
            
            System.out.println("用户退出: " + user.getUsername());
        }
    }
}
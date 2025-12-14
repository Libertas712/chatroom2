package com.chatroom.servlet;

import com.chatroom.model.Message;
import com.chatroom.model.User;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // 设置响应编码
        resp.setContentType("text/html;charset=UTF-8");

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user != null) {
            // 从在线用户列表中移除
            ServletContext context = getServletContext();
            List<User> onlineUsers = (List<User>) context.getAttribute("onlineUsers");
            if (onlineUsers != null) {
                onlineUsers.removeIf(u -> u.getUsername().equals(user.getUsername()));
            }

            // 添加退出通知消息
            List<Message> messages = (List<Message>) context.getAttribute("messages");
            if (messages != null) {
                messages.add(new Message("系统通知", "用户 " + user.getUsername() + " 离开了聊天室"));
            }

            session.invalidate();
        }

        resp.sendRedirect("login.jsp");
    }
}
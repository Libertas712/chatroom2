package com.chatroom.servlet;

import com.chatroom.model.Message;
import com.chatroom.model.User;

import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        String content = req.getParameter("message");
        String receiver = req.getParameter("receiver"); // 新增：接收者
        User user = (User) req.getSession().getAttribute("user");
        String username = user != null ? user.getUsername() : "匿名用户";

        if (content != null && !content.trim().isEmpty()) {
            ServletContext context = getServletContext();
            List<Message> messages = (List<Message>) context.getAttribute("messages");
            if (messages == null) {
                messages = new ArrayList<>();
                context.setAttribute("messages", messages);
            }

            // 创建消息，如果是私聊则传入receiver
            Message message;
            if (receiver != null && !receiver.trim().isEmpty() && !receiver.equals("all")) {
                message = new Message(username, content, receiver);
            } else {
                message = new Message(username, content);
            }
            messages.add(message);
        }

        resp.sendRedirect("chat.jsp");
    }
}
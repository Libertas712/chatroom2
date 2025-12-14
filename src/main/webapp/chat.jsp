<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.chatroom.model.Message, com.chatroom.model.User, java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>聊天室 v2.0 - 支持私聊</title>
    <link rel="stylesheet" href="css/style.css">
    <style>
        .private-msg {
            color: #ff6b6b;
            font-style: italic;
        }
        .system-msg {
            color: #666;
            font-style: italic;
        }
        .message-input {
            display: flex;
            gap: 10px;
            margin-top: 10px;
        }
        .message-input select {
            padding: 8px;
            border: 1px solid #ddd;
            border-radius: 4px;
        }
    </style>
</head>
<body>
<div class="chat-container">
    <header>
        <h2>在线聊天室 v2.0</h2>
        <div>欢迎：<strong><%= user.getUsername() %></strong> | <a href="logout">退出</a></div>
    </header>
    <div class="chat-content">
        <div class="messages" id="messageArea">
            <%
                ServletContext context = application;
                List<Message> messages = (List<Message>) context.getAttribute("messages");
                if (messages != null) {
                    for (Message msg : messages) {
                        String displayMsg = msg.getContent();
                        String msgClass = "";

                        if (msg.getUsername().equals("系统通知")) {
                            msgClass = "system-msg";
                        } else if (msg.isPrivate()) {
                            // 私聊消息：只显示给发送者和接收者
                            if (msg.getUsername().equals(user.getUsername()) ||
                                    msg.getReceiver().equals(user.getUsername())) {
                                displayMsg = "【私聊给 " + msg.getReceiver() + "】" + displayMsg;
                                msgClass = "private-msg";
                            } else {
                                continue; // 不显示给其他人
                            }
                        }
            %>
            <p class="<%= msgClass %>">
                <strong><%= msg.getUsername() %>:</strong>
                <%= displayMsg %>
                <small>(<%= msg.getTimestamp().toLocalTime() %>)</small>
            </p>
            <%
                    }
                }
            %>
        </div>
        <div class="online-users">
            <h4>在线用户 (<span id="onlineCount">0</span>)</h4>
            <ul id="userList">
                <%
                    List<User> onlineUsers = (List<User>) context.getAttribute("onlineUsers");
                    if (onlineUsers != null) {
                        for (User u : onlineUsers) {
                %>
                <li><%= u.getUsername() %></li>
                <%
                        }
                    }
                %>
            </ul>
        </div>
    </div>
    <footer>
        <form action="chat" method="post" onsubmit="return validateMessage()">
            <div class="message-input">
                <input type="text" name="message" id="messageInput" placeholder="输入消息..." required style="flex: 1;">

                <select name="receiver" id="receiverSelect">
                    <option value="all">💬 所有人</option>
                    <%
                        if (onlineUsers != null) {
                            for (User u : onlineUsers) {
                                if (!u.getUsername().equals(user.getUsername())) {
                    %>
                    <option value="<%= u.getUsername() %>">📩 私聊：<%= u.getUsername() %></option>
                    <%
                                }
                            }
                        }
                    %>
                </select>

                <button type="submit">发送</button>
            </div>
        </form>
    </footer>
</div>

<script>
    // 自动滚动到底部
    function scrollToBottom() {
        var messageArea = document.getElementById('messageArea');
        if (messageArea) {
            messageArea.scrollTop = messageArea.scrollHeight;
        }
    }

    // 更新在线用户计数
    function updateOnlineCount() {
        var userList = document.getElementById('userList');
        if (userList) {
            var count = userList.getElementsByTagName('li').length;
            document.getElementById('onlineCount').textContent = count;
        }
    }

    // 验证消息
    function validateMessage() {
        var message = document.getElementById('messageInput').value.trim();
        if (message === '') {
            alert('请输入消息内容');
            return false;
        }
        return true;
    }

    // 页面加载完成后执行
    window.onload = function() {
        scrollToBottom();
        updateOnlineCount();
    };
</script>
</body>
</html>
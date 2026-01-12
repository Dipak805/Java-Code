<%@ page import="com.app.model.User" %>
<%
User user = (User) session.getAttribute("user");
%>
<h2>Welcome <%= user.getName() %></h2>

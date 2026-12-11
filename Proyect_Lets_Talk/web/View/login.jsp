<%-- 
    Document   : login.jsp
    Created on : 24 nov 2026, 17:42:34
    Author     : lgome
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleAdd.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <h2>LOGIN!</h2>
        <form action="${pageContext.request.contextPath}/LoginServlet" method="post" novalidate>
            
            <label for="user">User name or email:</label>
            <input type="text" id="user" name="userName" required>
            <br><br>

            <label for="password">Password:</label>
            <input type="password" id="password" name="userPassword">
            <br><br>

            <button type="submit" name="b" value="log">Login</button>
            <button type="submit" name="b" value="reg">Register</button>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>

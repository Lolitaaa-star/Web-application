<%-- 
    Document   : registerPAge
    Created on : 26 nov 2026, 16:53:27
    Author     : lgome
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleAdd.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register</title>
    </head>
    <body>
        <h2>REGISTER!</h2>
        <form action="${pageContext.request.contextPath}/RegisterServlet" method="post">
            
            <label for="user">User name:</label>
            <input type="text" id="user" name="userName" required>
            <br><br>
            
            <label for="user">User email:</label>
            <input type="text" id="email" name="userEmail" required>
            <br><br>

            <label for="password">Password (at least 8 characters):</label>
            <input type="password" id="password" name="userPassword">
            <br><br>

            <button type="submit" name="reg" value="sub">Create</button>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>

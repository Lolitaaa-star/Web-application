<%-- 
    Document   : createComent
    Created on : 30 nov 2026, 16:30:43
    Author     : lgome
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleAdd.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create Coment</title>
    </head>
    <body>
        <h2>ADD NEW COMMENT</h2>
        <form action="${pageContext.request.contextPath}/CreateCommentServlet" method="post">
            
            <label for="nameSong">Song name:</label>
            <input type="text" id="song" name="songName">
            <br><br>
            
            <label for="duration">Comment:</label>
            <input type="text" id="text" name="coment">
            <br><br>

            <button type="submit" name="save" value="add">ADD</button>
            <button type="submit" name="before" value="back">BACK</button>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>

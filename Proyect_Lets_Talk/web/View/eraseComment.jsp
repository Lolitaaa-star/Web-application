<%-- 
    Document   : eraseComent
    Created on : 8 dic 2026, 13:52:07
    Author     : lgome
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleAdd.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Erase comment</title>
    </head>
    <body>
        <h2>ERASE COMMENT</h2>
        <form action="${pageContext.request.contextPath}/EraseCommentServlet" method="post">
            
            <label for="nameSong">Song name:</label>
            <input type="text" id="song" name="songName">
            <br><br>


            <button type="submit" name="delete" value="erase">ERASE</button>
            <button type="submit" name="coment" value="back">BACK</button>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>


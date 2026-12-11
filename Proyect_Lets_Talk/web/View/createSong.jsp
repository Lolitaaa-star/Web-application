<%-- 
    Document   : createSong
    Created on : 29 nov 2026, 23:30:06
    Author     : lgome
<link rel="stylesheet" href="./styles.css" />
--%>
 
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleAdd.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Create Song</title>
    </head>
    <body>
        <h2>ADD NEW SONG</h2>
        <form action="${pageContext.request.contextPath}/CreateSongServlet" method="post">
            
            <label for="nameSong">Song name:</label>
            <input type="text" id="song" name="songName">
            <br><br>

            <label for="singer">Singer:</label>
            <input type="text" id="singer" name="singerName">
            <br><br>
            
            <label for="album">Album:</label>
            <input type="text" id="album" name="albumName">
            <br><br>
            
            <label for="duration">Duration:</label>
            <input type="text" id="time" name="duration">
            <br><br>

            <button type="submit" name="save" value="add">ADD</button>
            <button type="button" onclick="window.location.href='${pageContext.request.contextPath}/SongServlet'">BACK</button>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>

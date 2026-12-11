<%-- 
    Document   : songPage
    Created on : 27 nov 2026, 1:04:08
    Author     : lgome
--%>

<%@page import="java.util.List"%>
<%@page import="java.util.List"%>
<%@page import="Model.Song"%>
<%@page import="EJB.CommentEJB"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Songs</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleSong.css">
    </head>
    <body>
        <h2>SONGS SECTIONS</h2>
        <form action="${pageContext.request.contextPath}/SongServlet" method="post">
           <div class="songs-grid">
<%
    int i = 2;
    List<Song> songs = (List<Song>) request.getAttribute("songs");
    if (songs != null) {
        for (Song song : songs) {
            String img = "f" + i + ".jpg";
%>
    <div class="song-square">
        <img src="<%= request.getContextPath() %>/Style/Image/<%=img%>" alt="<%= song.getName() %>">
        <div class="song-info">
            <div class="song-title"><%= getNameSong(song.getSongID()) %></div>
            <div class="song-meta"><%= getSinger(song.getSongID()) %> · <%= changeFormat(song.getDuration()) %></div>
            <div class="song-meta"><%= getAlbum(song.getSongID()) %></div>
        </div>
    </div>
<%
    i++;
    if(i == 7)
        i = 2;
        }
    }
%>
        </div>

            <div class="buttons">
            <button type="submit" name="back" value="welcome">BACK</button>
            <button type="submit" name="add" value="song">ADD SONG</button>
        </div>
            
        </form> 
        
<%!
    CommentEJB coment = new CommentEJB();
    public String changeFormat(int duration){
        String time;
        
        int min = 0, act = duration;
        while(act >= 60){
            act = act - 60;
            min++;
        }
        time = Integer.toString(min) + ":" + Integer.toString(act);
        return time;
    }

    public String getNameSong(int id){
        String name = coment.getNameSong(id);

        return name;
    }

    public String getSinger(int id){
        String singer = coment.getSinger(id);

        return singer;
    }

    public String getAlbum(int id){
        String album = coment.getAlbum(id);

        return album;
    }
    %>
    </body>
</html>
<%-- 
    Document   : comentPart
    Created on : 27 nov 2026, 1:03:53
    Author     : lgome
--%>

<%@page import="Model.Comment"%>
<%@page import="java.util.List"%>
<%@page import="java.util.List"%>
<%@page import="EJB.CommentEJB"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/styleComent.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Comment</title>
    </head>
    <body>
        <h2>COMMENT SECTION</h2>
        <form action="${pageContext.request.contextPath}/CommentServlet" method="post">
           <div class="coments-grid">
<%
    List<Comment> coments = (List<Comment>) request.getAttribute("coments");
    if (coments != null) {
        for (Comment coment : coments) {
%>
    <div class="coment">
        
        <div>
            <div class="coment-user"><%= coment.getNameUser() %></div>
            <div class="coment-singer"><%= getSinger(coment.getNameSong()) %> </div>
            <div class="coment-album"><%= getAlbum(coment.getNameSong()) %></div>
            <div class="coment-song"><%= getNameSong(coment.getNameSong()) %></div>
            <div class="coment-section"><%= coment.getComent() %></div>
        </div>
    </div>
<%
        }
    }
%>
</div>

            <div class="buttons">
            <button type="submit" name="back" value="welcome">BACK</button>
            <button type="submit" name="add" value="coment">ADD COMMENT</button>
            <button type="submit" name="delete" value="erase">ERASE COMMENT</button>
            </div>
            
        </form> 
    <%!
        CommentEJB coment = new CommentEJB();
        
        public String getSinger(int id){
            String singer = coment.getSinger(id);
            return singer;
        }

        public String getAlbum(int id){
            String album = coment.getAlbum(id);
            return album;
        }

        public String getNameSong(int id){
            String name = coment.getNameSong(id);

            return name;
        }
            %>
    </body>
</html>
<%-- 
    Document   : principalPage.jsp
    Created on : 24 nov 2026, 17:43:01
    Author     : lgome
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<link rel="stylesheet" href="${pageContext.request.contextPath}/Style/CSS/stylePrincipal.css">

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Principal page</title>
    </head>
    <body>
        <h2>WELCOME TO LET'S TALK!</h2>
        <form action="${pageContext.request.contextPath}/PrincipalServlet" method="post">
            <div class="section">
                 <div class="text-welcome">
                    <p>You are now in Let's talk, a web were you can coment about any song
                    that is upload in the page, so if you don't see the one you want in the 
                    SONG sections, feel free to add it and the coment in the COMENT section.</p>
                    <p>This comunitie allows people of different music taste, language, 
                        country, or opinnions to share anything they want to.</p>
                    <p>Fell free to talk but be responsible of your acts, if you hurt someone.</p>
                    <p>Enjoy and be kind with everybody.</p>
                 </div>
            <img src="../Style/Image/f1.jpg" alt="Portada" width="400">
            
                <div class="text-welcome">
                    <p></p>
                 </div>
            </div>

            <div class="group-buttons">
            <button type="submit" name="access" value="song">SONGS</button>
            <button type="submit" name="access" value="coment">COMMENT</button>
            </div>
            
            <% if (request.getAttribute("error") != null) { %>
                <p style="color:red;"><%= request.getAttribute("error") %></p>
            <% } %>
            
        </form> 
        
    </body>
</html>

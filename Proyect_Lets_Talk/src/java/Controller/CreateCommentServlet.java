/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import EJB.CommentEJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.sql.SQLException;

/**
 *
 * @author lgome
 */
@WebServlet("/CreateCommentServlet")

public class CreateCommentServlet extends HttpServlet {
    
    private CommentEJB createCEJB;
    
    /**
     * Consturctor of the class CreateCommentServlet, it creates an object of 
     * CommentEJB so it can comunicates with the part of the data base
     */
    public CreateCommentServlet(){
        createCEJB = new CommentEJB();
    }
    
    /**
     * Method for when a user request something with the GET HTTP method,
     * it directs to the process method
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 

        throws ServletException, IOException {
        process(request, response);
    }
    
    /**
     * Method for when a user request something with the POST HTTP method,
     * it directs to the process method
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 

        throws ServletException, IOException {
            process(request, response);
    }
    
    /**
     * Method to create the response for the user actions, as can be clicking a 
     * button
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
public void process(HttpServletRequest request,
        HttpServletResponse response)
        throws ServletException, IOException {

    // parameters
    HttpSession session = request.getSession();
    String nameU = (String) session.getAttribute("name");
    String nameSong = request.getParameter("songName");
    String coment = request.getParameter("coment");
    String singer = createCEJB.getSinger(createCEJB.getSongID(nameSong));
    String album = createCEJB.getAlbum(createCEJB.getSongID(nameSong));

    // button
    //back
    String accion1 = request.getParameter("before");

    if ("back".equals(accion1)) {
        request.getRequestDispatcher("/CommentServlet").forward(request, response);
        return;
    }
        
    String action2 = request.getParameter("save");

    if ("add".equals(action2)) {

        boolean exists;

        try {
            exists = createCEJB.songExist(singer, album, nameSong);

            if (exists) {

                boolean insert = createCEJB.insertComent(
                    nameU, coment, nameSong);

                if (insert) {
                    response.sendRedirect(
                        request.getContextPath() + "/CommentServlet");
                    return;

                } else {
                    request.setAttribute("error", "Error in the server");
                    request.getRequestDispatcher(
                        "/View/createComment.jsp").forward(request, response);
                    return;
                }

            } else {
                request.setAttribute("error", "Song not added in the web");
                request.getRequestDispatcher(
                    "/View/createComment.jsp").forward(request, response);
                return;
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
            throw new ServletException("Error creating comment", ex);
        }
    }
}

}


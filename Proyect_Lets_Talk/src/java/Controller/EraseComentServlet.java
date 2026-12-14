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
@WebServlet("/EraseCommentServlet")

public class EraseComentServlet extends HttpServlet{
    
    private CommentEJB comentEJB;
    
    /**
     * Consturctor of the class EraseCommentServlet, it creates an object of 
     * CommentEJB so it can comunicates with the part of the data base
     */
    public EraseComentServlet(){
        comentEJB = new CommentEJB();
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
    public void process(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        //parameters
        HttpSession session = request.getSession();
        String nameU = (String) session.getAttribute("name");
        String nameSong = request.getParameter("songName");
            
        //button pressed
        //back
        String accion1 = request.getParameter("coment");

        if ("back".equals(accion1)) {
            request.getRequestDispatcher("/CommentServlet").forward(request, response);
            return;
        }
        //erase
        String accion2 = request.getParameter("delete");

        if ("erase".equals(accion2)) {
            boolean is = false;
            try{
                is = comentEJB.comentForUser(nameSong, nameU);
            
                if(is){
                    
                    boolean delete = comentEJB.deleteComent(nameSong, nameU);
                    
                    if(delete){
                        request.getRequestDispatcher("/CommentServlet").forward(request, response);
                        return;
                    }else{
                        request.setAttribute("error", "Error in the server"); //informs of the error
                        request.getRequestDispatcher( "/View/eraseComment.jsp").forward(request, response); //repite
                        return;
                    }
                }else{
                    request.setAttribute("error", "Not comment made by you for this song"); //informs of the error
                    request.getRequestDispatcher("/View/eraseComment.jsp").forward(request, response); //repite
                }
            }catch(SQLException ex) {
                ex.printStackTrace();
                throw new ServletException("Error eliminating the comment", ex);
            }
           
        }
    }

}

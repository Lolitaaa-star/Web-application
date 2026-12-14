/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author lgome
 */
@WebServlet("/PrincipalServlet")
//PARTE PARA BORRAR COMENTARIOS PROPIOS O LA SESION 
public class PrincipalServlet extends HttpServlet{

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
        String accion = request.getParameter("access");

        if ("song".equals(accion)) {
            response.sendRedirect(request.getContextPath() + "/SongServlet"); //pass to the next page
        } else if ("coment".equals(accion)) {
            response.sendRedirect(request.getContextPath() + "/CommentServlet"); //pass to page to register
        }
    }

}
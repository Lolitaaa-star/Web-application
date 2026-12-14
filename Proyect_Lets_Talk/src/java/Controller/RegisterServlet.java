/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author lgome
 */
import EJB.RegisterEJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/RegisterServlet")

public class RegisterServlet extends HttpServlet{
    
    private RegisterEJB registerEJB;
    
    /**
     * Consturctor of the class RegisterServlet, it creates an object of 
     * RegisterEJB so it can comunicates with the part of the data base
     * 
     * @throws ServletException
     */
    @Override
    public void init() throws ServletException{
        this.registerEJB = new RegisterEJB();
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
        String accion1 = request.getParameter("reg");

        if ("sub".equals(accion1)) {
            //parameters
            String name = request.getParameter("userName");
            String email = request.getParameter("userEmail");
            String password = request.getParameter("userPassword");
            
            //create the new user
            boolean create = registerEJB.createUser(name, email, password);
            
            if(create){
                request.getSession().setAttribute("name", name); //creates de sesion
            
                response.sendRedirect(request.getContextPath() + "/View/login.jsp"); //pass to the next page
            }
            else{
                request.setAttribute("error", "Format of the user or password was incorrect"); //informs of the error
            
                request.getRequestDispatcher("/View/registerPage.jsp").forward(request, response); //repite
            }
            
        }
    }

}

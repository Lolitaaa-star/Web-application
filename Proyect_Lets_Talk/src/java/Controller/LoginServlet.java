/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author lgome
 */
import EJB.LoginEJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;



@WebServlet("/LoginServlet")

public class LoginServlet extends HttpServlet{
    
    private LoginEJB loginEJB;
    
    /**
     * Consturctor of the class LoginServlet, it creates an object of 
     * LoginEJB so it can comunicates with the part of the data base
     * 
     * @throws ServletException
     */
    @Override
    public void init() throws ServletException{
        this.loginEJB = new LoginEJB();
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
        String accion1 = request.getParameter("b");

        if ("log".equals(accion1)) {
            //parameters
            String name = request.getParameter("userName");
            String password = request.getParameter("userPassword");
            
            //check the user or email exits
            boolean rigth = false;
            boolean email = false;
            
            for(int i=0; i<name.length(); i++){
                if(name.charAt(i) == '@')
                    email = true;
            }
            //check is the name is the mail to do the other check
            
            if(email){
                try {
                    rigth = loginEJB.checkEmail(name, password);
                } catch (SQLException ex) {
                    System.getLogger(LoginServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
        
            }else{
                try {
                    rigth = loginEJB.checkUser(name, password);
                } catch (SQLException ex) {
                    System.getLogger(LoginServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                }
            }
        
            //if the user exits
            if(rigth){
                if(email){
                    try {
                        name = loginEJB.getName(name, password);
                    } catch (SQLException ex) {
                        System.getLogger(LoginServlet.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
                request.getSession().setAttribute("name", name); //creates de sesion
            
                response.sendRedirect(request.getContextPath() + "/View/principalPage.jsp"); //pass to the next page
            }
            else{
                request.setAttribute("error", "User or password incorrect"); //informs of the error
            
                request.getRequestDispatcher("/View/login.jsp").forward(request, response); //repite
            }
        } else if ("reg".equals(accion1)) {
            response.sendRedirect(request.getContextPath() + "/View/registerPage.jsp"); //pass to page to register
        }
    }
}
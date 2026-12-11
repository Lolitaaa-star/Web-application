/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJB;

import DAO.UserDAO;
import jakarta.servlet.ServletException;

/**
 *
 * @author lgome
 */
public class RegisterEJB {
    
    private UserDAO userDAO;
    
    public RegisterEJB(){
        this.userDAO = new UserDAO();
    }
    
    public boolean createUser(String userName, String userEmail, String password) throws ServletException{
        return userDAO.createUser(userName, userEmail, password);
    }
}

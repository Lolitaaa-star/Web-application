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
    
    /**
     * Constructor of the class, creates a new UserDAO to connect with the 
     * data base
     */
    public RegisterEJB(){
        this.userDAO = new UserDAO();
    }
    
    /**
     * Method to create a new object of Users in the data base
     * @param userName name of the user, it must be unique
     * @param userEmail email of the user
     * @param password password of the user
     * @return true if it was created, false otherwise
     * @throws ServletException 
     */
    public boolean createUser(String userName, String userEmail, String password) throws ServletException{
        return userDAO.createUser(userName, userEmail, password);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJB;

import DAO.UserDAO;
import java.sql.SQLException;

/**
 *
 * @author lgome
 */

public class LoginEJB {
  
    private UserDAO userDAO;
    
    /**
     * Constructor of the class, creates a new UserDAO to connect with the 
     * data base
     */
    public LoginEJB(){
        userDAO = new UserDAO();
    }
    
    /**
     * Method to see if the user exists
     * @param userName the name of the user is trying to enter the data base
     * @param password the password of the user to get in
     * @return true if the user exists in the data base, false otherwise
     * @throws SQLException 
     */
    public boolean checkUser(String userName, String password) throws SQLException{
        return userDAO.checkUser(userName, password);
    }
    
    /**
     * Method to see if the email of the user is connected to one user of the
     * data base
     * @param userEmail email is trying to see if it exists
     * @param password the password of the user to get in
     * @return true if the user exist with that email, false otherwise
     * @throws SQLException 
     */
    public boolean checkEmail(String userEmail, String password) throws SQLException{
        return userDAO.checkEmail(userEmail, password);
    }
    
    
    /**
     * Method to get the name of the user given their email
     * @param userEmail email that identifies a unique user
     * @param password the password of the user
     * @return the unique name of the user
     * @throws SQLException 
     */
    public String getName(String userEmail, String password) throws SQLException{
        return userDAO.getName(userEmail, password);
    }
  
}

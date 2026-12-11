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
    
    public LoginEJB(){
        userDAO = new UserDAO();
    }
    
    public boolean checkUser(String userName, String password) throws SQLException{
        return userDAO.checkUser(userName, password);
    }
    
    public boolean checkEmail(String userEmail, String password) throws SQLException{
        return userDAO.checkEmail(userEmail, password);
    }
    
    public String getName(String userEmail, String password) throws SQLException{
        return userDAO.getName(userEmail, password);
    }
  
}

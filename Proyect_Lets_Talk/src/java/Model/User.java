/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author lgome
 */
public class User {
    private String userName;
    private String email;
    private String password;
    
    /**
     * Cosntructor of the class
     * 
     * @param userName name of the user it must be unique
     * @param email of the user, to identify it is unique
     * @param password of the user it must be more than 7 characters
     */
    public User(String userName, String email, String password){
        this.userName = userName;
        this.email = email;
        this.password = password;
    }
    
    /**
     * Method to get the name of the user
     * @return userName
     */
    public String getUserName(){
        return userName;
    }
    
    /**
     * Method to set a new name for the user
     * @param newName 
     */
    public void setUserName(String newName){
        userName = newName;
    }
    
    /**
     * Method to get the email of the user
     * @return email
     */
    public String getEmail(){
        return email;
    }
    
    /**
     * Method to set a new email for the user
     * @param newEmail 
     */
    public void setEmail(String newEmail){
        email = newEmail;
    }
    
    /**
     * Method to get the password of the user
     * @return password
     */
    public String getPassword(){
        return password;
    }
    
    /**
     * Method to set a new password for the user
     * @param newPassword 
     */
    public void setPassword(String newPassword){
        password = newPassword;
    }
}

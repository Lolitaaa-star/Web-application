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
    
    public User(String userName, String email, String password){
        this.userName = userName;
        this.email = email;
        this.password = password;
    }
    
    public String getUserName(){
        return userName;
    }
    
    public void setUserName(String newName){
        userName = newName;
    }
    
    public String getEmail(){
        return email;
    }
    
    public void setEmail(String newEmail){
        email = newEmail;
    }
    
    public String getPassword(){
        return password;
    }
    
    public void setPassword(String newPassword){
        password = newPassword;
    }
}

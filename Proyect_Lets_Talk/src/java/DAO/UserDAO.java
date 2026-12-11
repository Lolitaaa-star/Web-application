/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DataBase.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

/**
 *
 * @author lgome
 */
public class UserDAO {
    
    public boolean checkUser(String userName, String password) throws SQLException{

        String consul = "SELECT * FROM Users WHERE Username = ? AND Password = ?";
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(consul)){
            
            ps.setString(1, userName);//see if userName is in the DB
            ps.setString(2, password);//see if password is in the DB with the userName
            
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) { //it does no exists
            e.printStackTrace();

            return false;
        }
    }
    
    public boolean checkEmail(String userEmail, String password) throws SQLException{

        String consul = "SELECT * FROM Users WHERE Email = ? AND Password = ?";
        
        try(Connection con = ConexionDB.conect();
             PreparedStatement ps = con.prepareStatement(consul)){
            
            ps.setString(1, userEmail);//see if Email is in the DB
            ps.setString(2, password);//see if password is in the DB with the Email
            
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) { //it does no exists
            e.printStackTrace();

            return false;
        }
    }
    
    public String getName(String userEmail, String password) throws SQLException{
        String name;
        String consul = "SELECT Username FROM Users WHERE Email = ? AND Password = ?";
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(consul)){
            
            ps.setString(1, userEmail);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                name = rs.getString("Username");
                return name;
            }
            return null;
        }catch(Exception e){
            e.printStackTrace();
            
            return null;
        }
    }
    
    public boolean createUser(String userName, String userEmail, String password){
        
        String consul = "INSERT INTO Users(Username, Email, Password) VALUES(? , ?, ?)";
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(consul)){
            
            ps.setString(1, userName);
            ps.setString(2, userEmail);
            ps.setString(3, password);
            
            ps.executeUpdate();
            
            return true;
        }catch(Exception e){
            e.printStackTrace();
            
            return false;
        }
    }
        
}


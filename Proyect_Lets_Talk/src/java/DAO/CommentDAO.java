/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DataBase.ConexionDB;
import Model.Comment;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lgome
 */
public class CommentDAO {
    
    public boolean songExist(String singer, String album, String nameSong) throws SQLException{
        String consul = "SELECT SongID FROM Song WHERE Singer = ? AND Album = ? AND NameSong = ?";
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(consul)){
            
            ps.setString(1, singer);//see if singer is in the DB
            ps.setString(2, album);//see if album is in the DB with the singer
            ps.setString(3, nameSong);//see if the nameSong is in the DB with the other values
            
            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) { //it does no exists
            e.printStackTrace();

            return false;
        }
    }
    
    public boolean insertComent(String nameU, String coment, String nameSong){
        //create the new value into the table
        String consul = "INSERT INTO ComentOfSong (NameUser, Coment, NameSong) " +
                        "SELECT u.UserName, ?, s.SongID " +
                        "FROM Song s, Users u " +
                        "WHERE s.NameSong = ? AND UserName = ?";
        
         try(Connection conect = ConexionDB.conect();
                PreparedStatement psInsert = conect.prepareStatement(consul)){

            psInsert.setString(1, coment);
            psInsert.setString(2, nameSong);
            psInsert.setString(3, nameU);
            
            int add = psInsert.executeUpdate();
            
            return add == 1;
        }catch(Exception e){
            e.printStackTrace();
            return false;
        }
         
    }
    
    public List<Comment> showComents(){
        List<Comment> coments = new ArrayList<>();
        String cons = "SELECT NameUser, Coment, NameSong FROM ComentOfSong";
        
        try{
            
            try(Connection conect = ConexionDB.conect();
                PreparedStatement ps = conect.prepareStatement(cons);
                ResultSet rs = ps.executeQuery()){
                    while(rs.next()){
                        Comment c = new Comment(
                        rs.getString("NameUser"),
                        rs.getString("Coment"),
                        rs.getInt("NameSong"));
                        
                        coments.add(c);
                    }
                }
        }catch(Exception e){
             e.printStackTrace();
        }
            
        return coments;

    }
    
public boolean comentForUser(String nameS, String nameU) {
    int id = getSongID(nameS);
    if (id == -1 || nameU == null) {
        return false;
    }

    String cons = "SELECT NameUser FROM ComentOfSong WHERE NameSong = ?";

    try (Connection con = ConexionDB.conect();
         PreparedStatement ps = con.prepareStatement(cons)) {

        ps.setInt(1, id);

        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                String name = rs.getString("NameUser");
                if (name != null && name.trim().equals(nameU.trim())) {
                    return true;
                }
            }
        }
        return false;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

public boolean deleteComent(String nameS, String nameU) {
    int id = getSongID(nameS);
    if (id == -1 || nameU == null) {
        return false;
    }

    String cons = "DELETE FROM ComentOfSong WHERE TRIM(NameUser) = ? AND NameSong = ?";

    try (Connection con = ConexionDB.conect();
         PreparedStatement ps = con.prepareStatement(cons)) {

        ps.setString(1, nameU.trim());
        ps.setInt(2, id);

        return ps.executeUpdate() > 0;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
}

    public int getSongID(String nameSong){
        String cons = "SELECT SongID FROM Song WHERE NameSong = ?";
        int id;
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(cons)){
            
            ps.setString(1, nameSong);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                id = rs.getInt("SongID");
                return id;
            }
            
        } catch (Exception e) { //it does no exists
            e.printStackTrace();
            return -1;
        }
        return -1;
    }
    
    public String getAlbum(int id){
        String cons = "SELECT Album FROM Song WHERE SongID = ?";
        String album;
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(cons)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                album = rs.getString("Album");
                return album;
            }
            
        } catch (Exception e) { //it does no exists
            e.printStackTrace();
            return null;
        }
        return null;
    }
    
    public String getSinger(int id){
        String cons = "SELECT Singer FROM Song WHERE SongID = ?";
        String singer;
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(cons)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                singer = rs.getString("Singer");
                return singer;
            }
            
        } catch (Exception e) { //it does no exists
            e.printStackTrace();
            return null;
        }
        return null;
    }
    
    public String getSong(int id){
        String cons = "SELECT NameSong FROM Song WHERE SongID = ?";
        String nameSong;
        
        try(Connection con = ConexionDB.conect();
            PreparedStatement ps = con.prepareStatement(cons)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                nameSong = rs.getString("NameSong");
                return nameSong;
            }
            
        } catch (Exception e) { //it does no exists
            e.printStackTrace();
            return null;
        }
        return null;
    }
}

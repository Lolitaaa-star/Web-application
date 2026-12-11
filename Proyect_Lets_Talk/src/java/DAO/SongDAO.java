/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import DataBase.ConexionDB;
import Model.Song;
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
public class SongDAO {
    
    public void addSong(String singer, String album, String nameSong, int time) throws SQLException{
         //create the new ID
        String cons1 = "SELECT COALESCE(MAX(SongID), 0) + 1 AS next_id FROM Song";
         //create the new value into the table
        String cons2 = "INSERT INTO Song(SongID, Singer, Album, NameSong, Duration) \n" +
                       "VALUES (?, ?, ?, ?, ?)";
        
        try(Connection conect = ConexionDB.conect()){
            int songID = 0;
            try (PreparedStatement psId = conect.prepareStatement(cons1);
                ResultSet rs = psId.executeQuery()) {
                if (rs.next()) {
                    songID = rs.getInt("next_id");
                }
            }
            
                
            try (PreparedStatement psInsert = conect.prepareStatement(cons2)) {
                psInsert.setInt(1, songID);
                psInsert.setString(2, singer);
                psInsert.setString(3, album);
                psInsert.setString(4, nameSong);
                psInsert.setInt(5, time);
                
                psInsert.executeUpdate();
            }
            
        } catch (ClassNotFoundException ex) {
            System.getLogger(SongDAO.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public List<Song> showSongs(){
        List<Song> songs = new ArrayList<>();
        String cons = "SELECT SongId, Singer, Album, NameSong, Duration FROM Song ORDER BY SongID";
        
        try{
            
            try(Connection conect = ConexionDB.conect();
                PreparedStatement ps = conect.prepareStatement(cons);
                ResultSet rs = ps.executeQuery()){
                    while(rs.next()){
                        Song s = new Song(
                        rs.getInt("SongID"),
                        rs.getString("Singer"),
                        rs.getString("Album"),
                        rs.getString("NameSong"),
                        rs.getInt("Duration"));
                        
                        songs.add(s);
                    }
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        
        return songs;
    }
}

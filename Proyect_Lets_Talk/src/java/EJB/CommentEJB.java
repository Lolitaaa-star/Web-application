/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJB;

import DAO.CommentDAO;
import Model.Comment;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author lgome
 */
public class CommentEJB {
    
    private CommentDAO comentDAO;
    
    public CommentEJB(){
        comentDAO = new CommentDAO();
    }
    
    public boolean insertComent(String nameU, String coment, String nameSong) throws SQLException{
        return comentDAO.insertComent(nameU, coment, nameSong);
    }
    
    public List<Comment> showComents() {
        return comentDAO.showComents();
    }
    
    public boolean songExist(String singer, String album, String nameSong) throws SQLException{
        return comentDAO.songExist(singer, album, nameSong);
    }
    
    public boolean comentForUser(String nameS, String nameU) throws SQLException{
        return comentDAO.comentForUser(nameS, nameU);
    }
    
    public boolean deleteComent(String nameS, String nameU) throws SQLException{
        return comentDAO.deleteComent(nameS, nameU);
    }
    
    public String getSinger(int id){
        return comentDAO.getSinger(id);
    }
    
    public String getAlbum(int id){
        return comentDAO.getAlbum(id);
    }
    
    public int getSongID(String nameSong){
        return comentDAO.getSongID(nameSong);
    }
    
    public String getNameSong(int id){
        return comentDAO.getSong(id);
    }
}

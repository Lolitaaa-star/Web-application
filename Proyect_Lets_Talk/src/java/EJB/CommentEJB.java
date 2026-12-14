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
    
    /**
     * Constructor of the class, creates a new CommentDAO to connect with the 
     * data base
     */
    public CommentEJB(){
        comentDAO = new CommentDAO();
    }
    
    /**
     * Method to create a new object in the data base of a comment
     * @param nameU the name of the user, that must exist in the data base
     * @param coment the comment created by the user
     * @param nameSong the number that identifies the song
     * @return true if it was done, false other wise
     * @throws SQLException 
     */
    public boolean insertComent(String nameU, String coment, String nameSong) throws SQLException{
        return comentDAO.insertComent(nameU, coment, nameSong);
    }
    
    /**
     * Method to get all the data that is in the data base, each of them as
     * an object of the class Comment
     * @return the list of comments that are in the data base
     */
    public List<Comment> showComents() {
        return comentDAO.showComents();
    }
    
    /**
     * Method to see if the song exists in the data base, so the comment
     * can be created
     * @param singer the singer of the song
     * @param album the album of the song
     * @param nameSong the name of the song
     * @return true if exist, false otherwise
     * @throws SQLException 
     */
    public boolean songExist(String singer, String album, String nameSong) throws SQLException{
        return comentDAO.songExist(singer, album, nameSong);
    }
    
    /**
     * Method to see if the user made a comment of the song
     * @param nameS song 
     * @param nameU name of the user to see if it made a comment
     * @return true if it made a comment about that song, false otherwise
     * @throws SQLException 
     */
    public boolean comentForUser(String nameS, String nameU) throws SQLException{
        return comentDAO.comentForUser(nameS, nameU);
    }
    
    /**
     * Method to delete the comment from the data base of the song made 
     * by the user
     * @param nameS name of the song 
     * @param nameU name of the user
     * @return true if it was done, false otherwise
     * @throws SQLException 
     */
    public boolean deleteComent(String nameS, String nameU) throws SQLException{
        return comentDAO.deleteComent(nameS, nameU);
    }
    
    /**
     * Method the get the singer of the song that is identified with a number
     * @param id the unique number of the song
     * @return the singer of the song
     */
    public String getSinger(int id){
        return comentDAO.getSinger(id);
    }
    
    /**
     * Method the get the album of the song that is identified with a number
     * @param id the unique number of the song
     * @return the album of the song
     */
    public String getAlbum(int id){
        return comentDAO.getAlbum(id);
    }
    
    /**
     * Method to get the id of the song given his name
     * @param nameSong the name of the song
     * @return the id of the song
     */
    public int getSongID(String nameSong){
        return comentDAO.getSongID(nameSong);
    }
    
    /**
     * Method the get the name of the song that is identified with a number
     * @param id the unique number of the song
     * @return the name of the song
     */
    public String getNameSong(int id){
        return comentDAO.getSong(id);
    }
}

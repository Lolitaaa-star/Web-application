/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EJB;

import DAO.SongDAO;
import Model.Song;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author lgome
 */
public class SongEJB {
    
    private SongDAO songDAO;
    
    /**
     * Constructor of the class, creates a new SongrDAO to connect with the 
     * data base
     */
    public SongEJB(){
        songDAO = new SongDAO();
    }
    
    /**
     * Method to create a new object Song to the data base
     * @param singer the singer of the song
     * @param album the album of the song
     * @param nameSong the name of the song
     * @param time the duration of the song
     * @throws SQLException 
     */
    public void addSong(String singer, String album, String nameSong, int time) throws SQLException{
        songDAO.addSong(singer, album, nameSong, time);
    }
    
    /**
     * Method to create a lists of songs that are actually in the data base,
     * creating objects of Song
     * @return a list of songs that are in the data base
     */
    public List<Song> showSongs(){
        return songDAO.showSongs();
    }
}

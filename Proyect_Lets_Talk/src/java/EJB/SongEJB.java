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
    
    public SongEJB(){
        songDAO = new SongDAO();
    }
    
    public void addSong(String singer, String album, String nameSong, int time) throws SQLException{
        songDAO.addSong(singer, album, nameSong, time);
    }
    
    public List<Song> showSongs(){
        return songDAO.showSongs();
    }
}

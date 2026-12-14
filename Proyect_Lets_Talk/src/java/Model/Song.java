/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author lgome
 */
public class Song {
    private int songID;
    private String singer;
    private String album;
    private String name;
    private int duration;
    
    /**
     * Constructor of the class
     * 
     * @param songID unique identifier of the song
     * @param singer the singer of the song
     * @param album the album the song is part of
     * @param name the name of the song
     * @param duration 
     */
    public Song(int songID, String singer, String album, String name, int duration){
        this.songID = songID;
        this.singer = singer;
        this.album = album;
        this.name = name;
        this.duration = duration;
    }
    
    /**
     * Method to get the song id
     * @return songID
     */
    public int getSongID(){
        return songID;
    }
    
    /**
     * Method to set a new id for the song
     * @param newSongID 
     */
    public void setSongID(int newSongID){
        songID = newSongID;
    }
    
    /**
     * Method to get the singer of the song
     * @return singer
     */
    public String getSinger(){
        return singer;
    }
    
    /**
     * Method to set a new singer for the song
     * @param newSinger 
     */
    public void setSinger(String newSinger){
        singer = newSinger;
    }
    
    /**
     * Method to get the album of the song
     * @return album
     */
    public String getAlbum(){
        return album;
    }
    
    /**
     * Method to set a new name of the album
     * @param newAlbum 
     */
    public void setAlbum(String newAlbum){
        album = newAlbum;
    }
    
    /**
     * Method to get the name of the song
     * @return name
     */
    public String getName(){
        return name;
    }
    
    /**
     * Method to set a new name for the song
     * @param newName 
     */
    public void setName(String newName){
        name = newName;
    }
    
    /**
     * Method to get the song duration
     * @return duration
     */
    public int getDuration(){
        return duration;
    }
    
    /**
     * Method to set a new duration of the song
     * @param newDuration 
     */
    public void setDuration(int newDuration){
        duration = newDuration;
    }
}

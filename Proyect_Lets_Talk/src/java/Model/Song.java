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
    
    public Song(int songID, String singer, String album, String name, int duration){
        this.songID = songID;
        this.singer = singer;
        this.album = album;
        this.name = name;
        this.duration = duration;
    }
    
    public int getSongID(){
        return songID;
    }
    
    public void setSongID(int newSongID){
        songID = newSongID;
    }
    
    public String getSinger(){
        return singer;
    }
    
    public void setSinger(String newSinger){
        singer = newSinger;
    }
    
    public String getAlbum(){
        return album;
    }
    
    public void setAlbum(String newAlbum){
        album = newAlbum;
    }
    
    public String getName(){
        return name;
    }
    
    public void setName(String newName){
        name = newName;
    }
    
    public int getDuration(){
        return duration;
    }
    
    public void setDuration(int newDuration){
        duration = newDuration;
    }
}

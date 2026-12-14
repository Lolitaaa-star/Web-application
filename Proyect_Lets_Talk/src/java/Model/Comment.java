/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author lgome
 */
public class Comment {
    private String nameUser;
    private String coment;
    private int nameSong;
    
    /**
     * Constructor of the class comment
     * @param nameUser the name of the user
     * @param coment the comment the user made
     * @param nameSong the number of the song the user is making a comment of
     */
    public Comment(String nameUser, String coment, int nameSong){
        this.nameUser = nameUser;
        this.coment = coment;
        this.nameSong = nameSong;
    }
    
    /**
     * Method to get the name of the user
     * @return nameUser the name of the user
     */
    public String getNameUser(){
        return nameUser;
    }
    
    /**
     * Method the put a new name of the user
     * @param newNameUser 
     */
    public void setNameUser(String newNameUser){
        nameUser = newNameUser;
    }
    
    /**
     * Method to get the number of the song
     * @return nameSong the number that identifies it as unique
     */
    public int getNameSong(){
        return nameSong;
    }
    
    /**
     * Method to set a new number for the song
     * @param newNameSong the new number
     */
    public void setNameSong(int newNameSong){
        nameSong = newNameSong;
    }
    
    /**
     * Method to get the comment
     * @return coment the comment made by the user 
     */
    public String getComent(){
        return coment;
    }
    
    /**
     * Method the set a new comment in the object
     * @param newComent the new comment created by the user
     */
    public void setComent(String newComent){
        coment = newComent;
    }
}

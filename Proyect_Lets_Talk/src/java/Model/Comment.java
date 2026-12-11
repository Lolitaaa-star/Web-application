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
    
    
    public Comment(String nameUser, String coment, int nameSong){
        this.nameUser = nameUser;
        this.coment = coment;
        this.nameSong = nameSong;
    }
    
    public String getNameUser(){
        return nameUser;
    }
    
    public void setNameUser(String newNameUser){
        nameUser = newNameUser;
    }
    
    public int getNameSong(){
        return nameSong;
    }
    
    public void setNameSong(int newNameSong){
        nameSong = newNameSong;
    }
    
    public String getComent(){
        return coment;
    }
    
    public void setComent(String newComent){
        coment = newComent;
    }
}

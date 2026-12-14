/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Song;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import EJB.SongEJB;

/**
 *
 * @author lgome
 */
@WebServlet("/SongServlet")

public class SongServlet extends HttpServlet{
    
    private SongEJB songEJB;
    
    /**
     * Consturctor of the class SongServlet, it creates an object of 
     * SongEJB so it can comunicates with the part of the data base
     */
    public SongServlet(){
        songEJB = new SongEJB();
    }
    
    /**
     * Method for when a user request something with the GET HTTP method,
     * it directs to the process method
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
           throws ServletException, IOException {
        process(request, response);
    }

    /**
     * Method for when a user request something with the POST HTTP method,
     * it directs to the process method
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
           throws ServletException, IOException {
        process(request, response);
    }
    
    /**
     * Method to create the response for the user actions, as can be clicking a 
     * button, and show the list of songs that are in the data base
     * 
     * @param request
     * @param response
     * @throws ServletException
     * @throws IOException 
     */
    public void process(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        //button pressed
        //go back
        String accion1 = request.getParameter("back");

        if ("welcome".equals(accion1)) {
            response.sendRedirect(request.getContextPath() + "/View/principalPage.jsp"); //pass to the next page
            return;
        }
        String accion2 = request.getParameter("add");

        //add song
        if ("song".equals(accion2)) {
            response.sendRedirect(request.getContextPath() + "/View/createSong.jsp");
            return;
        }
        
        
        //songs shown
        List<Song> songs = new ArrayList<>();
        songs = songEJB.showSongs();
            
        request.setAttribute("songs", songs);
        request.getRequestDispatcher("/View/songPage.jsp").forward(request, response);

    }

}

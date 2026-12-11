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
    
    public SongServlet(){
        songEJB = new SongEJB();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
           throws ServletException, IOException {
        process(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
           throws ServletException, IOException {
        process(request, response);
    }
    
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

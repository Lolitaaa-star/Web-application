/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import EJB.SongEJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 *
 * @author lgome
 */

@WebServlet("/CreateSongServlet")

public class CreateSongServlet extends HttpServlet {
    
    private SongEJB songEJB;
    
    public CreateSongServlet(){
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
            //parameters
            String singer = request.getParameter("singerName");
            String album = request.getParameter("albumName");
            String nameSong = request.getParameter("songName");
            String duration = request.getParameter("duration");
            int time= 0;
            time = Integer.parseInt(duration);
            
            String action2 = request.getParameter("action");
            
            if("back".equals(action2)){
                response.sendRedirect( "/SongServlet");
                return;
            }
            
            try{
                songEJB.addSong(singer, album, nameSong, time);
            }catch(Exception e){
                throw new ServletException("Error in the consult", e);
            }
            
            //button
            String action1 = request.getParameter("save");
            
            if("add".equals(action1)){
                response.sendRedirect(request.getContextPath() + "/SongServlet");
                return;
            }
            
    }
}

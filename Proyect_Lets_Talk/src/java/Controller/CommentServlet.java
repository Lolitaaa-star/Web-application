/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

/**
 *
 * @author lgome
 */

import EJB.CommentEJB;
import Model.Comment;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lgome
 */
@WebServlet("/CommentServlet")

public class CommentServlet extends HttpServlet{
    
    private CommentEJB comentEJB;
    
    public CommentServlet(){
        comentEJB = new CommentEJB();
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

        //add coment
        if ("coment".equals(accion2)) {
            response.sendRedirect(request.getContextPath() + "/View/createComment.jsp");
            return;
        }
        String accion3 = request.getParameter("delete");

        //erase
        if ("erase".equals(accion3)) {
            response.sendRedirect(request.getContextPath() + "/View/eraseComment.jsp");
            return;
        }

        //songs shown
        List<Comment> coments = new ArrayList<>(); 
        coments = comentEJB.showComents();
        
        request.setAttribute("coments", coments);
        request.getRequestDispatcher("/View/commentPart.jsp").forward(request, response);
    }

}


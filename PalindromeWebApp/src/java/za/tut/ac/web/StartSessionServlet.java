/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package za.tut.ac.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author User
 */
public class StartSessionServlet extends HttpServlet {

  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session=request.getSession(true);
        initializeSession(session);
        
        RequestDispatcher disp=request.getRequestDispatcher("number.html");
        disp.forward(request, response);
    }
    private void initializeSession(HttpSession session){
        
        int tot=0, cntNP=0, cntP = 0;
       List<Integer> list = null;
       
       session.setAttribute("list", list);
        session.setAttribute("tot", tot);
        session.setAttribute("cntNP", cntNP);
        session.setAttribute("cntP", cntP);
        
    }

    
   

}

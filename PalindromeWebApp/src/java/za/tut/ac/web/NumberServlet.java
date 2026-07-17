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
import javax.ejb.EJB;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import za.ac.tut.model.NumberPalindromeSBLocal;

/**
 *
 * @author User
 */
public class NumberServlet extends HttpServlet {
@EJB
private NumberPalindromeSBLocal nps;
   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session=request.getSession();
        List<Integer> list=new ArrayList<>();
        int number=Integer.parseInt(request.getParameter("num"));
        list.add(number);
        if(nps.isValid(number)){
            boolean isPalindrome=nps.isPalindrome(number);
            updateSession(session, isPalindrome);
            int reversedNum=nps.reversedNumber(number);
            list.add(number);
            request.setAttribute("num", number);
            request.setAttribute("isPalindrome", isPalindrome);
            request.setAttribute("reversed", reversedNum);
            
            
            RequestDispatcher disp=request.getRequestDispatcher("outcome.jsp");
            disp.forward(request, response);
        }
        
    }
    private void updateSession(HttpSession session, boolean isPalindrome){
        int tot=(Integer)session.getAttribute("tot");
        tot++;
        session.setAttribute("tot", tot);
        
        if(!isPalindrome){
            int cntNP=(Integer)session.getAttribute("cntNP");
            cntNP++;
            session.setAttribute("cntNP", cntNP);
        }
        
        if(isPalindrome){
            int cntP=(Integer)session.getAttribute("cntP");
            cntP++;
            session.setAttribute("cntP", cntP);
        }
        
        List<Integer> list=(List<Integer>)session.getAttribute("list");
        
    }

}

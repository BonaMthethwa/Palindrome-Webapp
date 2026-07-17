<%-- 
    Document   : summary
    Created on : 07 Jun 2024, 9:21:13 PM
    Author     : User
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Summary Page</title>
    </head>
    <body>
        <h1>Summary</h1>
        <%
            
            List<Integer> list=(List<Integer>)session.getAttribute("list");
            int tot=(Integer)session.getAttribute("tot");
            int cntP=(Integer)session.getAttribute("cntP");
            int cntNP=(Integer)session.getAttribute("cntNP");
        %>
            
        
       
            
            <%
                for(int x=0; x<list.size();x++){
                    int number=list.get(x);
             %>
             <p>
                 <b><%=number%></b>
             </p>
             <%
                }
            %>
        
        <p>
            Numbers entered:<%=tot%>
            Number of Palindromes:<%=cntP%></b>
            Number of Non-Palindromes:<%=cntNP%></b>
        </p>
    </body>
</html>

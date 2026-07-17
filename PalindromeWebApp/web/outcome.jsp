<%-- 
    Document   : outcome
    Created on : 07 Jun 2024, 9:11:42 PM
    Author     : User
--%>

<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Outcome Page</title>
    </head>
    <body>
        <h1>Outcome</h1>
        <%
            int num=(Integer)request.getAttribute("num");
            boolean isPalindrome=(Boolean)request.getAttribute("isPalindrome");
            int reversed=(Integer)request.getAttribute("reversed");
            
        %>
        <p>
            Results:
            <br>
            Number entered:<b><%=num%></b>
            <br>
            Number reversed:<b><%=reversed%></b>
            <br>
            Is it a Palindrome:<b><%=isPalindrome%></b>
            <br>
            Click <a href="number.html">here</a> to add another number.
            <br>
            Click <a href="summary.jsp">here</a> to view summary.
        </p>
    </body>
</html>

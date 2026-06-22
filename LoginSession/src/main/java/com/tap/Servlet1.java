package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


public class Servlet1 extends HttpServlet {

    int count = 3;

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if (password.equals("MAR2026")) {

            out.println("<h2>Hi " + username + " Welcome to Homepage</h2>");

        } 
        else if (count > 1) {

            count--;

            out.println("<h3>Incorrect Password</h3>");
            out.println("<h3>" + count + " Attempts Left</h3>");

        } 
        else {

            // Create session
            HttpSession session = request.getSession();

            // Store username in session
            session.setAttribute("username", username);
            // Redirect to Servlet2
            response.sendRedirect("Servlet2");
        }
    }
}
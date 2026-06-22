package com.tap;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;


public class Servlet2 extends HttpServlet {

    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();

        String username = (String) session.getAttribute("username");

        out.println("<h2>Hey " + username + " Attempts Over. Contact Admin</h2>");
        out.println("<h3>Servlet2 Executed</h3>");
    }
}
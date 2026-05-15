package com.demo.jav103_sum25_demo1;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "StudentServlet", value = "/StudentServlet")
public class StudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("The student name: " + request.getParameter("firstname") + " " + request.getParameter("lastname"));
        out.println("<br>");
        out.println("Country: " + request.getParameter("country"));
        out.println("<br>");

        String[] languages = request.getParameterValues("favouriteLang");

        out.println("Favourite Language: ");
        if (languages != null) {
            for (int i = 0; i < languages.length; i++) {
                out.println(languages[i] + (i < languages.length - 1 ? ", " : ""));
            }
        } else {
            out.println("None selected");
        }

        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
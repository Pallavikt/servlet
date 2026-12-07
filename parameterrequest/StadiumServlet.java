package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/stadium",loadOnStartup = 1)

public class StadiumServlet extends GenericServlet {

    public StadiumServlet(){
        System.out.println("Stadium Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("service inside Stadium servlet..");

        System.out.println(servletRequest.getParameter("stadiumName"));
        System.out.println(servletRequest.getParameter("city"));
        System.out.println(servletRequest.getParameter("country"));
        System.out.println(servletRequest.getParameter("capacity"));
        System.out.println(servletRequest.getParameter("sportType"));
        System.out.println(servletRequest.getParameter("homeTeam"));
        System.out.println(servletRequest.getParameter("openedYear"));
        System.out.println(servletRequest.getParameter("surfaceType"));
        System.out.println(servletRequest.getParameter("hasRoof"));
        System.out.println(servletRequest.getParameter("ticketPrice"));

        System.out.println();
        System.out.println("--Header--");

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("API-Key"));
        System.out.println(httpServletRequest.getHeader("Host"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data Saved Successfully..!");
    }
}

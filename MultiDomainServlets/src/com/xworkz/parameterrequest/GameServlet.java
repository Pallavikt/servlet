package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/game",loadOnStartup = 1)

public class GameServlet extends GenericServlet {

    public GameServlet(){
        System.out.println("Game Servlet created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside Game Servlet..");

        System.out.println("Title: "+servletRequest.getParameter("title"));
        System.out.println("Genre: "+servletRequest.getParameter("genre"));
        System.out.println("Platform: "+servletRequest.getParameter("platform"));
        System.out.println("Developer: "+servletRequest.getParameter("developer"));
        System.out.println("Release Year: "+servletRequest.getParameter("releaseYear"));
        System.out.println("multiplayer: "+servletRequest.getParameter("multiplayer"));
        System.out.println("age Rating: "+servletRequest.getParameter("ageRating"));
        System.out.println("Size: "+servletRequest.getParameter("sizeGB"));
        System.out.println("Engine: "+servletRequest.getParameter("engine"));

        System.out.println();
        System.out.println("--Header--");

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        System.out.println("Device Id: "+httpServletRequest.getHeader("Device-ID"));
        System.out.println("Region: "+httpServletRequest.getHeader("Region"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome..!");
        writer.println("Data Saved Successfully");
    }

}

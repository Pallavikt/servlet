package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/museum",loadOnStartup = 1)

public class MusuemServlet extends GenericServlet {

    public MusuemServlet(){
        System.out.println("Museum Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Service inside Museum Servlet..");

        System.out.println(servletRequest.getParameter("museumName"));
        System.out.println(servletRequest.getParameter("city"));
        System.out.println(servletRequest.getParameter("country"));
        System.out.println(servletRequest.getParameter("theme"));
        System.out.println(servletRequest.getParameter("establishedYear"));
        System.out.println(servletRequest.getParameter("entryFee"));
        System.out.println(servletRequest.getParameter("openingHours"));
        System.out.println(servletRequest.getParameter("famousArtifact"));
        System.out.println(servletRequest.getParameter("audioGuideAvailable"));
        System.out.println(servletRequest.getParameter("dailyVisitors"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Curator-Token"));
        System.out.println(httpServletRequest.getHeader("Accept-Language"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");
    }

}


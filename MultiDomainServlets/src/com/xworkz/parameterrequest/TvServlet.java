package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/tv",loadOnStartup = 1)


public class TvServlet extends GenericServlet {

    public TvServlet(){
        System.out.println("TV Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside TV Servlet..");

        System.out.println("Brand: "+servletRequest.getParameter("brand"));
        System.out.println("Model: "+servletRequest.getParameter("model"));
        System.out.println("screenSize: "+servletRequest.getParameter("screenSize"));
        System.out.println("resolution: "+servletRequest.getParameter("resolution"));
        System.out.println("panelType: "+servletRequest.getParameter("panelType"));
        System.out.println("isSmart: "+servletRequest.getParameter("isSmart"));
        System.out.println("os: "+servletRequest.getParameter("os"));
        System.out.println("hdmiPorts: "+servletRequest.getParameter("hdmiPorts"));
        System.out.println("price: "+servletRequest.getParameter("price"));
        System.out.println("warranty: "+servletRequest.getParameter("warranty"));


        System.out.println();
        System.out.println("---Header---");
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Client-Type"));
        System.out.println(httpServletRequest.getHeader("X-Token"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to Saloon..!");
        writer.println("Data saved successfully..");
    }

}

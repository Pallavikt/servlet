package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/land", loadOnStartup = 1)

public class LandServlet extends GenericServlet {

    public LandServlet() {
        System.out.println("Land Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside Land Servlet..");

        System.out.println(servletRequest.getParameter("surveyNumber"));
        System.out.println(servletRequest.getParameter("ownerName"));
        System.out.println(servletRequest.getParameter("areaSqFt"));
        System.out.println(servletRequest.getParameter("landType"));
        System.out.println(servletRequest.getParameter("village"));
        System.out.println(servletRequest.getParameter("district"));
        System.out.println(servletRequest.getParameter("state"));
        System.out.println(servletRequest.getParameter("pricePerSqFt"));
        System.out.println(servletRequest.getParameter("isLitigationFree"));
        System.out.println(servletRequest.getParameter("facing"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Surveyor-ID"));
        System.out.println(httpServletRequest.getHeader("Authorization"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");

    }
}

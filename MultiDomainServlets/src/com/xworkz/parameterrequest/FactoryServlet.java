package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/factory",loadOnStartup = 1)

public class FactoryServlet extends GenericServlet {

    public FactoryServlet(){
        System.out.println("Factory Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside FactoryServlet..");

        System.out.println(servletRequest.getParameter("factoryName"));
        System.out.println(servletRequest.getParameter("productManufactured"));
        System.out.println(servletRequest.getParameter("workerCount"));
        System.out.println(servletRequest.getParameter("location"));
        System.out.println(servletRequest.getParameter("establishedYear"));
        System.out.println(servletRequest.getParameter("shiftCount"));
        System.out.println(servletRequest.getParameter("safetyCertified"));
        System.out.println(servletRequest.getParameter("annualTurnover"));
        System.out.println(servletRequest.getParameter("managerName"));
        System.out.println(servletRequest.getParameter("powerConsumptionMW"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("License-No"));
        System.out.println(httpServletRequest.getHeader("Inspector-Name"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");
    }
}

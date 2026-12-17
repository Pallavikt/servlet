package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/waterwash",loadOnStartup = 1)

public class WaterWashServlet extends GenericServlet {

    public WaterWashServlet(){
        System.out.println("Water Wash Servlet created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside Water Wash Servlet..");

        System.out.println(servletRequest.getParameter("vehicleNumber"));
        System.out.println(servletRequest.getParameter("vehicleType"));
        System.out.println(servletRequest.getParameter("ownerName"));
        System.out.println(servletRequest.getParameter("phoneNumber"));
        System.out.println(servletRequest.getParameter("washPackage"));
        System.out.println(servletRequest.getParameter("foamWash"));
        System.out.println(servletRequest.getParameter("interiorVacuum"));
        System.out.println(servletRequest.getParameter("underbodyWash"));
        System.out.println(servletRequest.getParameter("totalCost"));
        System.out.println(servletRequest.getParameter("deliveryTime"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Center-Code"));
        System.out.println(httpServletRequest.getHeader("Staff-ID"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");
    }
}

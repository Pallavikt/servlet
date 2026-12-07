package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/car",loadOnStartup = 1)

public class CarSparePartServlet extends GenericServlet {

    public CarSparePartServlet(){
        System.out.println("CarSparePartServlet  created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside CarSparePartServlet ...");

        System.out.println(servletRequest.getParameter("partName"));
        System.out.println(servletRequest.getParameter("partNumber"));
        System.out.println(servletRequest.getParameter("carBrand"));
        System.out.println(servletRequest.getParameter("carModel"));
        System.out.println(servletRequest.getParameter("manufactureYear"));
        System.out.println(servletRequest.getParameter("material"));
        System.out.println(servletRequest.getParameter("weightKg"));
        System.out.println(servletRequest.getParameter("warrantyMonths"));
        System.out.println(servletRequest.getParameter("price"));
        System.out.println(servletRequest.getParameter("stockQuantity"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Dealer-ID"));
        System.out.println(httpServletRequest.getHeader("OEM-Auth"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");

    }
}
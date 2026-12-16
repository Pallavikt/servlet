package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/street",loadOnStartup = 1)

public class StreetServlet extends GenericServlet {
    public StreetServlet(){
        System.out.println("Street Servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println();
        System.out.println("Service inside Street Servlet..");

        String streetName = servletRequest.getParameter("streetName");
        String area = servletRequest.getParameter("area");
        String city = servletRequest.getParameter("city");
        String pincode = servletRequest.getParameter("pincode");
        String lengthKm = servletRequest.getParameter("lengthKm");
        String isOneWay = servletRequest.getParameter("isOneWay");

        int convertedPincode = Integer.parseInt(pincode);
        double convertedLength = Double.parseDouble(lengthKm);
        boolean convertedOneWay = Boolean.parseBoolean(isOneWay);

        System.out.println("Street Name: " + streetName);
        System.out.println("Area: " + area);
        System.out.println("City: " + city);
        System.out.println("Pincode: " + convertedPincode);
        System.out.println("Length (km): " + convertedLength);
        System.out.println("Is One Way: " + convertedOneWay);

        PrintWriter printWriter = servletResponse.getWriter();
        if (convertedLength <= 0) {
            printWriter.println("Street length must be greater than 0 km..");
        }

        printWriter.println("Street Data Processed..");
    }
}
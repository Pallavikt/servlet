package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
public class VehicleRegistrationServlet extends GenericServlet {

    public VehicleRegistrationServlet() {
        System.out.println("VehicleRegistration servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside VehicleRegistration servlet");
        System.out.println("Owner Name: " + servletRequest.getParameter("ownerName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Vehicle Number: " + servletRequest.getParameter("vehicleNumber"));
        System.out.println("Vehicle Make: " + servletRequest.getParameter("make"));
        System.out.println("Vehicle Model: " + servletRequest.getParameter("model"));
        System.out.println("Vehicle Type: " + servletRequest.getParameter("vehicleType"));
        System.out.println("Fuel Type: " + servletRequest.getParameter("fuelType"));
        System.out.println("Manufacturing Year: " + servletRequest.getParameter("year"));
        System.out.println("Purchase Date: " + servletRequest.getParameter("purchaseDate"));
        System.out.println("Engine Number: " + servletRequest.getParameter("engineNumber"));
        System.out.println("Chassis Number: " + servletRequest.getParameter("chassisNumber"));
        System.out.println("Insurance Expiry: " + servletRequest.getParameter("insuranceExpiry"));
        System.out.println("Vehicle Photo: " + servletRequest.getParameter("photo"));
        System.out.println("Additional Notes: " + servletRequest.getParameter("notes"));

        servletResponse.getWriter().println("Vehicle Registration Data Submitted Successfully..!");
    }
}

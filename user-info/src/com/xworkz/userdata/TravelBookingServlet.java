package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/travel", loadOnStartup = 1)
public class TravelBookingServlet extends GenericServlet {

    public TravelBookingServlet() {
        System.out.println("TravelBooking servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside TravelBooking servlet");
        System.out.println("Traveller Name: " + servletRequest.getParameter("travellerName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("From City: " + servletRequest.getParameter("fromCity"));
        System.out.println("Destination: " + servletRequest.getParameter("destination"));
        System.out.println("Departure Date: " + servletRequest.getParameter("departureDate"));
        System.out.println("Return Date: " + servletRequest.getParameter("returnDate"));
        System.out.println("No. of Travellers: " + servletRequest.getParameter("travellers"));
        System.out.println("Travel Class: " + servletRequest.getParameter("classType"));
        System.out.println("Transport: " + servletRequest.getParameter("transport"));
        System.out.println("Departure Time: " + servletRequest.getParameter("departureTime"));
        System.out.println("Budget: " + servletRequest.getParameter("budget"));
        System.out.println("Passport Number: " + servletRequest.getParameter("passport"));
        System.out.println("Meal Preference: " + servletRequest.getParameter("meal"));
        System.out.println("Special Requests: " + servletRequest.getParameter("requests"));

        servletResponse.getWriter().println("Travel Booking Data Submitted Successfully..!");
    }
}

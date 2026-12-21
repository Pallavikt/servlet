package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    public HotelBookingServlet() {
        System.out.println("HotelBooking servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside HotelBooking servlet");
        System.out.println("Guest Name: " + servletRequest.getParameter("guestName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Check-in Date: " + servletRequest.getParameter("checkIn"));
        System.out.println("Check-out Date: " + servletRequest.getParameter("checkOut"));
        System.out.println("Arrival Time: " + servletRequest.getParameter("arrivalTime"));
        System.out.println("Number of Guests: " + servletRequest.getParameter("guests"));
        System.out.println("Number of Rooms: " + servletRequest.getParameter("rooms"));
        System.out.println("Room Type: " + servletRequest.getParameter("roomType"));
        System.out.println("Bed Type: " + servletRequest.getParameter("bedType"));
        System.out.println("Preferred Floor: " + servletRequest.getParameter("floor"));
        System.out.println("Budget Per Night: " + servletRequest.getParameter("budget"));
        System.out.println("ID Proof: " + servletRequest.getParameter("idProof"));
        System.out.println("Room Color Preference: " + servletRequest.getParameter("roomColor"));
        System.out.println("Special Requests: " + servletRequest.getParameter("requests"));

        servletResponse.getWriter().println("Hotel Booking Data Submitted Successfully..!");
    }
}

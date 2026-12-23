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
        System.out.println("TravelBookingServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside TravelBookingServlet");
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

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>TravelBooking</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Travel Booking Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

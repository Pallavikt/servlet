package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/event", loadOnStartup = 1)
public class EventRegistrationServlet extends GenericServlet {

    public EventRegistrationServlet() {
        System.out.println("EventRegistrationServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside EventRegistrationServlet");
        System.out.println("Full Name: " + servletRequest.getParameter("name"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Event Date: " + servletRequest.getParameter("eventDate"));
        System.out.println("Number of Tickets: " + servletRequest.getParameter("tickets"));
        System.out.println("Ticket Type: " + servletRequest.getParameter("ticketType"));
        System.out.println("Organization: " + servletRequest.getParameter("organization"));
        System.out.println("Designation: " + servletRequest.getParameter("designation"));
        System.out.println("City: " + servletRequest.getParameter("city"));
        System.out.println("Meal Preference: " + servletRequest.getParameter("meal"));
        System.out.println("Arrival Time: " + servletRequest.getParameter("arrivalTime"));
        System.out.println("T-shirt Size: " + servletRequest.getParameter("tshirtSize"));
        System.out.println("Website: " + servletRequest.getParameter("website"));
        System.out.println("Subscribe to Newsletter: " + servletRequest.getParameter("newsletter"));
        System.out.println("Comments: " + servletRequest.getParameter("comments"));

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>EventRegistration</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Event Registration Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

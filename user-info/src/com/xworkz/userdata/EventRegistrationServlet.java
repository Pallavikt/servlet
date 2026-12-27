package com.xworkz.userdata;

import com.xworkz.userdata.dto.EventRegistrationDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

@WebServlet(urlPatterns = "/event", loadOnStartup = 1)
public class EventRegistrationServlet extends GenericServlet {

    public EventRegistrationServlet() {
        System.out.println("EventRegistrationServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String fullName = servletRequest.getParameter("name");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawEventDate = servletRequest.getParameter("eventDate");
        Date eventDate = (rawEventDate != null && !rawEventDate.trim().isEmpty()) ? Date.valueOf(rawEventDate.trim()) : null;
        String rawTickets = servletRequest.getParameter("tickets");
        int numberOfTickets = (rawTickets != null && !rawTickets.trim().isEmpty()) ? Integer.parseInt(rawTickets.trim()) : 0;
        String ticketType = servletRequest.getParameter("ticketType");
        String organization = servletRequest.getParameter("organization");
        String designation = servletRequest.getParameter("designation");
        String city = servletRequest.getParameter("city");
        String mealPreference = servletRequest.getParameter("meal");
        String rawArrivalTime = servletRequest.getParameter("arrivalTime");
        Time arrivalTime = (rawArrivalTime != null && !rawArrivalTime.trim().isEmpty())
                ? Time.valueOf(LocalTime.parse(rawArrivalTime.trim())) : null;
        String tshirtSize = servletRequest.getParameter("tshirtSize");
        String website = servletRequest.getParameter("website");
        String rawNewsletter = servletRequest.getParameter("newsletter");
        boolean subscribeNewsletter = "true".equalsIgnoreCase(rawNewsletter) || "on".equalsIgnoreCase(rawNewsletter);
        String comments = servletRequest.getParameter("comments");

        System.out.println("Full Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Event Date: " + eventDate);
        System.out.println("Number of Tickets: " + numberOfTickets);
        System.out.println("Ticket Type: " + ticketType);
        System.out.println("Organization: " + organization);
        System.out.println("Designation: " + designation);
        System.out.println("City: " + city);
        System.out.println("Meal Preference: " + mealPreference);
        System.out.println("Arrival Time: " + arrivalTime);
        System.out.println("T-shirt Size: " + tshirtSize);
        System.out.println("Website: " + website);
        System.out.println("Subscribe to Newsletter: " + subscribeNewsletter);
        System.out.println("Comments: " + comments);

        EventRegistrationDto eventDto = new EventRegistrationDto();
        eventDto.setName(fullName);
        eventDto.setEmail(email);
        eventDto.setMobile(mobileNo);
        eventDto.setEventDate(eventDate);
        eventDto.setTickets(numberOfTickets);
        eventDto.setTicketType(ticketType);
        eventDto.setOrganization(organization);
        eventDto.setDesignation(designation);
        eventDto.setCity(city);
        eventDto.setMeal(mealPreference);
        eventDto.setArrivalTime(arrivalTime);
        eventDto.setTshirtSize(tshirtSize);
        eventDto.setWebsite(website);
        eventDto.setNewsletter(subscribeNewsletter);
        eventDto.setComments(comments);

        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(eventDto);
        System.out.println("Save Result: " + save);

        boolean isSuccess = save != null && save.contains("Successfully");

        String title = isSuccess ? "Success!" : "Validation Error!";
        String alertClass = isSuccess ? "alert-success" : "alert-danger";

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Event Registration Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2>" + title + "</h2>" +
                        "<div class='alert " + alertClass + " mt-4' role='alert'>" +
                        (save != null ? save : "Something went wrong. Please try again.") +
                        "</div>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div>" +
                        "</div>" +
                        "</div>" +
                        "</body>" +
                        "</html>"
        );
    }
}

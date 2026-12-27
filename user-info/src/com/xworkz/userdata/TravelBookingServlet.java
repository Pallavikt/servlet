package com.xworkz.userdata;

import com.xworkz.userdata.dto.TravelBookingDto;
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

@WebServlet(urlPatterns = "/travel", loadOnStartup = 1)
public class TravelBookingServlet extends GenericServlet {
    TravelBookingDto travelDto = new TravelBookingDto();

    public TravelBookingServlet() {
        System.out.println("TravelBookingServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String travellerName = servletRequest.getParameter("travellerName");
        String email = servletRequest.getParameter("email");

        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String fromCity = servletRequest.getParameter("fromCity");
        String destination = servletRequest.getParameter("destination");
        String rawDepartureDate = servletRequest.getParameter("departureDate");
        Date departureDate = (rawDepartureDate != null && !rawDepartureDate.trim().isEmpty())
                ? Date.valueOf(rawDepartureDate.trim()) : null;
        String rawReturnDate = servletRequest.getParameter("returnDate");
        Date returnDate = (rawReturnDate != null && !rawReturnDate.trim().isEmpty())
                ? Date.valueOf(rawReturnDate.trim()) : null;
        String rawTravellers = servletRequest.getParameter("travellers");
        int numberOfTravellers = (rawTravellers != null && !rawTravellers.trim().isEmpty())
                ? Integer.parseInt(rawTravellers.trim()) : 0;
        String classType = servletRequest.getParameter("classType");
        String transport = servletRequest.getParameter("transport");
        String rawDepartureTime = servletRequest.getParameter("departureTime");
        Time departureTime = (rawDepartureTime != null && !rawDepartureTime.trim().isEmpty())
                ? Time.valueOf(LocalTime.parse(rawDepartureTime.trim())) : null;
        String rawBudget = servletRequest.getParameter("budget");
        double budget = (rawBudget != null && !rawBudget.trim().isEmpty()) ? Double.parseDouble(rawBudget.trim()) : 0.0;
        String passportNumber = servletRequest.getParameter("passport");
        String mealPreference = servletRequest.getParameter("meal");
        String specialRequests = servletRequest.getParameter("requests");

        System.out.println("Traveller Name: " + travellerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("From City: " + fromCity);
        System.out.println("Destination: " + destination);
        System.out.println("Departure Date: " + departureDate);
        System.out.println("Return Date: " + returnDate);
        System.out.println("No. of Travellers: " + numberOfTravellers);
        System.out.println("Travel Class: " + classType);
        System.out.println("Transport: " + transport);
        System.out.println("Departure Time: " + departureTime);
        System.out.println("Budget: " + budget);
        System.out.println("Passport Number: " + passportNumber);
        System.out.println("Meal Preference: " + mealPreference);
        System.out.println("Special Requests: " + specialRequests);

        travelDto.setTravellerName(travellerName);
        travelDto.setEmail(email);
        travelDto.setMobile(mobileNo);
        travelDto.setFromCity(fromCity);
        travelDto.setDestination(destination);
        travelDto.setDepartureDate(departureDate);
        travelDto.setReturnDate(returnDate);
        travelDto.setTravellers(numberOfTravellers);
        travelDto.setClassType(classType);
        travelDto.setTransport(transport);
        travelDto.setDepartureTime(departureTime);
        travelDto.setBudget(budget);
        travelDto.setPassport(passportNumber);
        travelDto.setMeal(mealPreference);
        travelDto.setRequests(specialRequests);

        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(travelDto);
        System.out.println("Save Result: " + save);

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

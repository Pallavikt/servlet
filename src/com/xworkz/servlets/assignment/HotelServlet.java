package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/hotel", loadOnStartup = 4)

public class HotelServlet extends GenericServlet {

    public HotelServlet(){
        System.out.println("Hotel Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println();
        System.out.println("Service inside Hotel Servlet..");

        String hotelName = servletRequest.getParameter("hotelName");
        String ownerName = servletRequest.getParameter("ownerName");
        String managerName = servletRequest.getParameter("managerName");
        String city = servletRequest.getParameter("city");
        String state = servletRequest.getParameter("state");
        String country = servletRequest.getParameter("country");
        String address = servletRequest.getParameter("address");
        String email = servletRequest.getParameter("email");
        String cuisineType = servletRequest.getParameter("cuisineType");
        String checkInTime = servletRequest.getParameter("checkInTime");
        String checkOutTime = servletRequest.getParameter("checkOutTime");
        String gstNumber = servletRequest.getParameter("gstNumber");
        String starRating = servletRequest.getParameter("starRating");
        String totalRooms = servletRequest.getParameter("totalRooms");
        String availableRooms = servletRequest.getParameter("availableRooms");
        String totalFloors = servletRequest.getParameter("totalFloors");
        String staffCount = servletRequest.getParameter("staffCount");
        String pincode = servletRequest.getParameter("pincode");
        String contactNumber = servletRequest.getParameter("contactNumber");
        String pricePerNight = servletRequest.getParameter("pricePerNight");
        String customerRating = servletRequest.getParameter("customerRating");
        String hasPool = servletRequest.getParameter("hasPool");
        String hasWifi = servletRequest.getParameter("hasWifi");
        String hasParking = servletRequest.getParameter("hasParking");
        String isPetFriendly = servletRequest.getParameter("isPetFriendly");

        int convertedStarRating = Integer.parseInt(starRating);
        int convertedTotalRooms = Integer.parseInt(totalRooms);
        int convertedAvailableRooms = Integer.parseInt(availableRooms);
        int convertedTotalFloors = Integer.parseInt(totalFloors);
        int convertedStaffCount = Integer.parseInt(staffCount);
        int convertedPincode = Integer.parseInt(pincode);
        long convertedContact = Long.parseLong(contactNumber);
        double convertedPrice = Double.parseDouble(pricePerNight);
        float convertedCustomerRating = Float.parseFloat(customerRating);
        boolean convertedPool = Boolean.parseBoolean(hasPool);
        boolean convertedWifi = Boolean.parseBoolean(hasWifi);
        boolean convertedParking = Boolean.parseBoolean(hasParking);
        boolean convertedPetFriendly = Boolean.parseBoolean(isPetFriendly);

        System.out.println("Hotel Name: " + hotelName);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Manager Name: " + managerName);
        System.out.println("City: " + city);
        System.out.println("State: " + state);
        System.out.println("Country: " + country);
        System.out.println("Address: " + address);
        System.out.println("Email: " + email);
        System.out.println("Cuisine Type: " + cuisineType);
        System.out.println("Check-In Time: " + checkInTime);
        System.out.println("Check-Out Time: " + checkOutTime);
        System.out.println("GST Number: " + gstNumber);
        System.out.println("Star Rating: " + convertedStarRating);
        System.out.println("Total Rooms: " + convertedTotalRooms);
        System.out.println("Available Rooms: " + convertedAvailableRooms);
        System.out.println("Total Floors: " + convertedTotalFloors);
        System.out.println("Staff Count: " + convertedStaffCount);
        System.out.println("Pincode: " + convertedPincode);
        System.out.println("Contact Number: " + convertedContact);
        System.out.println("Price Per Night: " + convertedPrice);
        System.out.println("Customer Rating: " + convertedCustomerRating);
        System.out.println("Has Pool: " + convertedPool);
        System.out.println("Has Wifi: " + convertedWifi);
        System.out.println("Has Parking: " + convertedParking);
        System.out.println("Is Pet Friendly: " + convertedPetFriendly);

        PrintWriter printWriter = servletResponse.getWriter();
        if (convertedPrice <= 0) {
            printWriter.println("Price per night must be greater than 0..");
        }

        if (convertedAvailableRooms < 0 || convertedAvailableRooms > convertedTotalRooms) {
            printWriter.println("Available rooms must be between 0 and total rooms..");
        }

        printWriter.println("Hotel Data Processed..");
    }
}
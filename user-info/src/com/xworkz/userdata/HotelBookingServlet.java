package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class

HotelBookingServlet extends GenericServlet {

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

        HttpServletRequest req = (HttpServletRequest) servletRequest;
        Part filePart = req.getPart("file");

        if (filePart != null && filePart.getSize() > 0) {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg") || lower.endsWith(".txt")
                    || lower.endsWith(".pdf") || lower.endsWith(".docx"))) {
                servletResponse.getWriter().println("Invalid file! Only JPEG, TXT, PDF, and DOCX allowed.");
                return;
            }

            File uploadDir = new File("C:/uploads");
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            filePart.write(uploadDir.getAbsolutePath() + File.separator + fileName);
            System.out.println("Uploaded File: " + fileName);
        }


        servletResponse.getWriter().println("Hotel Booking Data Submitted Successfully..!");
    }
}

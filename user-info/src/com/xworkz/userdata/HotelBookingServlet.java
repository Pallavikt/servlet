package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.File;
import java.nio.file.Paths;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

@MultipartConfig
@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    public HotelBookingServlet() {
        System.out.println("HotelBookingServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside HotelBookingServlet");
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
        System.out.println("ID Proof Number: " + servletRequest.getParameter("idProof"));
        System.out.println("Room Color Preference: " + servletRequest.getParameter("roomColor"));
        System.out.println("Special Requests: " + servletRequest.getParameter("requests"));

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("file");

        System.out.println("Upload ID Proof: " +
                (filePart != null ? filePart.getSubmittedFileName() : "No file selected"));

        if (filePart != null && filePart.getSize() > 0) {

            String fileName = Paths.get(filePart.getSubmittedFileName())
                    .getFileName().toString();

            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg") || lower.endsWith(".jpg")
                    || lower.endsWith(".txt") || lower.endsWith(".pdf")
                    || lower.endsWith(".docx"))) {

                servletResponse.getWriter().println(
                        "<!DOCTYPE html>" +
                                "<html>" +
                                "<head>" +
                                "<title>Invalid File</title>" +
                                "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                                "</head>" +
                                "<body class='bg-light'>" +
                                "<div class='container mt-5'>" +
                                "<div class='alert alert-danger text-center'>" +
                                "<h4>Invalid File!</h4>" +
                                "<p>Only JPEG, JPG, TXT, PDF, and DOCX files are allowed.</p>" +
                                "<a href='javascript:history.back()' class='btn btn-danger'>Go Back</a>" +
                                "</div>" +
                                "</div>" +
                                "</body>" +
                                "</html>"
                );
                return;
            }

            File upldir = new File("C:/uploads");

            if (!upldir.exists()) {
                upldir.mkdir();
            }

            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);
        }

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>HotelBooking</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Hotel Booking Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

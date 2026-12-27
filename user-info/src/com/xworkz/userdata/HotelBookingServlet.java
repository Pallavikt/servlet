package com.xworkz.userdata;

import com.xworkz.userdata.dto.HotelBookingDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.File;
import java.nio.file.Paths;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

@MultipartConfig
@WebServlet(urlPatterns = "/hotel", loadOnStartup = 1)
public class HotelBookingServlet extends GenericServlet {

    HotelBookingDto hotelDto = new HotelBookingDto();

    public HotelBookingServlet() {
        System.out.println("HotelBookingServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String guestName = servletRequest.getParameter("guestName");
        String email = servletRequest.getParameter("email");
        long mobileNo = Long.parseLong(servletRequest.getParameter("mobile"));
        //long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawCheckIn = servletRequest.getParameter("checkIn");
        Date checkInDate = (rawCheckIn != null && !rawCheckIn.trim().isEmpty()) ? Date.valueOf(rawCheckIn.trim()) : null;
        String rawCheckOut = servletRequest.getParameter("checkOut");
        Date checkOutDate = (rawCheckOut != null && !rawCheckOut.trim().isEmpty()) ? Date.valueOf(rawCheckOut.trim()) : null;
        String rawArrivalTime = servletRequest.getParameter("arrivalTime");
        Time arrivalTime = (rawArrivalTime != null && !rawArrivalTime.trim().isEmpty())
                ? Time.valueOf(LocalTime.parse(rawArrivalTime.trim())) : null;
        String rawGuests = servletRequest.getParameter("guests");
        int numberOfGuests = (rawGuests != null && !rawGuests.trim().isEmpty()) ? Integer.parseInt(rawGuests.trim()) : 0;
        String rawRooms = servletRequest.getParameter("rooms");
        int numberOfRooms = (rawRooms != null && !rawRooms.trim().isEmpty()) ? Integer.parseInt(rawRooms.trim()) : 0;
        String roomType = servletRequest.getParameter("roomType");
        String bedType = servletRequest.getParameter("bedType");
        String rawFloor = servletRequest.getParameter("floor");
        int preferredFloor = (rawFloor != null && !rawFloor.trim().isEmpty()) ? Integer.parseInt(rawFloor.trim()) : 0;
        String rawBudget = servletRequest.getParameter("budget");
        double budgetPerNight = (rawBudget != null && !rawBudget.trim().isEmpty()) ? Double.parseDouble(rawBudget.trim()) : 0.0;
        String idProof = servletRequest.getParameter("idProof");
        String roomColor = servletRequest.getParameter("roomColor");
        String specialRequests = servletRequest.getParameter("requests");

        System.out.println("Guest Name: " + guestName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Check-in Date: " + checkInDate);
        System.out.println("Check-out Date: " + checkOutDate);
        System.out.println("Arrival Time: " + arrivalTime);
        System.out.println("Number of Guests: " + numberOfGuests);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Room Type: " + roomType);
        System.out.println("Bed Type: " + bedType);
        System.out.println("Preferred Floor: " + preferredFloor);
        System.out.println("Budget Per Night: " + budgetPerNight);
        System.out.println("ID Proof: " + idProof);
        System.out.println("Room Color Preference: " + roomColor);
        System.out.println("Special Requests: " + specialRequests);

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

            String filePath = null;

            File upldir = new File("C:/uploads");

            if (!upldir.exists()) {
                upldir.mkdir();
            }

             filePath = "c:/uploads/"+fileName;

            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);

            hotelDto.setGuestName(guestName);
            hotelDto.setEmail(email);
            hotelDto.setMobile(mobileNo);
            hotelDto.setCheckIn(checkInDate);
            hotelDto.setCheckOut(checkOutDate);
            hotelDto.setArrivalTime(arrivalTime);
            hotelDto.setGuests(numberOfGuests);
            hotelDto.setRooms(numberOfRooms);
            hotelDto.setRoomType(roomType);
            hotelDto.setBedType(bedType);
            hotelDto.setFloor(preferredFloor);
            hotelDto.setBudget(budgetPerNight);
            hotelDto.setIdProof(idProof);
            hotelDto.setRoomColor(roomColor);
            hotelDto.setRequests(specialRequests);
            hotelDto.setFileName(filePath);

            UserService userService = new UserServiceImpl();
            String save = userService.validateAndSave(hotelDto);
            System.out.println("Save Result: " + save);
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

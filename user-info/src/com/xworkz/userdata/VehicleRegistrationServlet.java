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

@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
public class VehicleRegistrationServlet extends GenericServlet {

    public VehicleRegistrationServlet() {
        System.out.println("VehicleRegistration servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside VehicleRegistration servlet");
        System.out.println("Owner Name: " + servletRequest.getParameter("ownerName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Vehicle Number: " + servletRequest.getParameter("vehicleNumber"));
        System.out.println("Vehicle Make: " + servletRequest.getParameter("make"));
        System.out.println("Vehicle Model: " + servletRequest.getParameter("model"));
        System.out.println("Vehicle Type: " + servletRequest.getParameter("vehicleType"));
        System.out.println("Fuel Type: " + servletRequest.getParameter("fuelType"));
        System.out.println("Manufacturing Year: " + servletRequest.getParameter("year"));
        System.out.println("Purchase Date: " + servletRequest.getParameter("purchaseDate"));
        System.out.println("Engine Number: " + servletRequest.getParameter("engineNumber"));
        System.out.println("Chassis Number: " + servletRequest.getParameter("chassisNumber"));
        System.out.println("Insurance Expiry: " + servletRequest.getParameter("insuranceExpiry"));
        System.out.println("Vehicle Photo: " + servletRequest.getParameter("photo"));
        System.out.println("Additional Notes: " + servletRequest.getParameter("notes"));

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("file");

        if (filePart != null || filePart.getSize() > 0) {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg")) || lower.endsWith(".txt") || lower.endsWith(".pdf") || lower.endsWith(".docx")) {
                servletResponse.getWriter().println("Invalid File! Only JPEG, TXT, PDF, and DOCX allowed.");
                return;
            }

            File upldir = new File("C:/uploads");
            if (!upldir.exists()) {
                upldir.mkdir();
            }
            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);
            System.out.println("Uploaded File: " + fileName);

            servletResponse.getWriter().println("Vehicle Registration Data Submitted Successfully..!");
        }
    }
}

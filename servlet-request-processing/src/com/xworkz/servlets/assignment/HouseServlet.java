package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/house", loadOnStartup = 6)
@MultipartConfig(maxFileSize = 500 * 1024)

public class HouseServlet extends GenericServlet {

    public HouseServlet() {
        System.out.println("House Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        PrintWriter printWriter = servletResponse.getWriter();

        String ownerName = req.getParameter("ownerName");
        String houseNumber = req.getParameter("houseNumber");
        String street = req.getParameter("street");
        String city = req.getParameter("city");
        String rentAmount = req.getParameter("rentAmount");
        String bedrooms = req.getParameter("bedrooms");

        double convertedRent = Double.parseDouble(rentAmount);
        int convertedBedrooms = Integer.parseInt(bedrooms);

        if (convertedRent <= 0) {
            printWriter.println("Rent amount must be greater than 0..");
            return;
        }

        Part houseImage = req.getPart("houseImage"); // concept: abstraction
        String fileName = houseImage.getSubmittedFileName();

        if (!fileName.toLowerCase().endsWith(".jpeg")) {
            printWriter.println("Only JPEG files are allowed..");
            return;
        }

        houseImage.write("C:\\uploads\\" + fileName);

        System.out.println("Owner Name: " + ownerName);
        System.out.println("House Number: " + houseNumber);
        System.out.println("Street: " + street);
        System.out.println("City: " + city);
        System.out.println("Rent: " + convertedRent);
        System.out.println("Bedrooms: " + convertedBedrooms);
        System.out.println("Saved File: " + fileName);

        printWriter.println("House Data and Image Processed..");
    }
}

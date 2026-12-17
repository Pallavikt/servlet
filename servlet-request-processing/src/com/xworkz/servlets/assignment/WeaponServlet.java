package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/weapon", loadOnStartup = 5)

public class WeaponServlet  extends GenericServlet {

    public WeaponServlet() {
        System.out.println("Weapon Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println();
        System.out.println("Service inside Weapon Servlet..");

        String weaponName = servletRequest.getParameter("weaponName");
        String category = servletRequest.getParameter("category");
        String manufacturer = servletRequest.getParameter("manufacturer");
        String originCountry = servletRequest.getParameter("originCountry");
        String caliber = servletRequest.getParameter("caliber");
        String weightKg = servletRequest.getParameter("weightKg");
        String effectiveRangeMeters = servletRequest.getParameter("effectiveRangeMeters");
        String magazineCapacity = servletRequest.getParameter("magazineCapacity");
        String manufactureYear = servletRequest.getParameter("manufactureYear");
        String isAutomatic = servletRequest.getParameter("isAutomatic");

        double convertedWeight = Double.parseDouble(weightKg);
        int convertedRange = Integer.parseInt(effectiveRangeMeters);
        int convertedCapacity = Integer.parseInt(magazineCapacity);
        int convertedYear = Integer.parseInt(manufactureYear);
        boolean convertedAutomatic = Boolean.parseBoolean(isAutomatic);

        System.out.println("Weapon Name: " + weaponName);
        System.out.println("Category: " + category);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.println("Origin Country: " + originCountry);
        System.out.println("Caliber: " + caliber);
        System.out.println("Weight (kg): " + convertedWeight);
        System.out.println("Effective Range (m): " + convertedRange);
        System.out.println("Magazine Capacity: " + convertedCapacity);
        System.out.println("Manufacture Year: " + convertedYear);
        System.out.println("Is Automatic: " + convertedAutomatic);

        PrintWriter printWriter = servletResponse.getWriter();
        if (convertedWeight <= 0) {
            printWriter.println("Weapon weight must be greater than 0 kg..");
        }
        if (convertedRange <= 0) {
            printWriter.println("Effective range must be greater than 0 meters..");
        }

        printWriter.println("Weapon Data Processed..");
    }
}
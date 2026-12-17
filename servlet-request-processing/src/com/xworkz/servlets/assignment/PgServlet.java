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

@WebServlet(urlPatterns = "/pg", loadOnStartup = 7)
@MultipartConfig(maxRequestSize = 5 * 1024 * 1024)

public class PgServlet extends GenericServlet {

    public PgServlet() {
        System.out.println("PG Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        HttpServletRequest req = (HttpServletRequest) servletRequest;
        PrintWriter printWriter = servletResponse.getWriter();

        String pgName = req.getParameter("pgName");
        String ownerName = req.getParameter("ownerName");
        String area = req.getParameter("area");
        String city = req.getParameter("city");
        String genderType = req.getParameter("genderType");
        String foodType = req.getParameter("foodType");

        double convertedRent = Double.parseDouble(req.getParameter("monthlyRent"));
        double convertedDeposit = Double.parseDouble(req.getParameter("securityDeposit"));
        int convertedSharing = Integer.parseInt(req.getParameter("sharingCount"));
        boolean convertedWifi = Boolean.parseBoolean(req.getParameter("hasWifi"));

        if (convertedRent <= 0) {
            printWriter.println("Monthly rent must be greater than 0..");
            return;
        }

        for (Part part : req.getParts()) {
            if (part.getSubmittedFileName() != null && !part.getSubmittedFileName().isEmpty()) {
                if (!part.getContentType().matches("image/(jpeg|jpg|png)")) {
                    printWriter.println("Only JPEG, JPG, and PNG files are allowed..");
                    return;
                }
                part.write("C:\\uploads\\" + part.getSubmittedFileName());
                System.out.println("Saved File: " + part.getSubmittedFileName());
            }
        }
        System.out.println("PG Name: " + pgName);
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Area: " + area);
        System.out.println("City: " + city);
        System.out.println("Gender Type: " + genderType);
        System.out.println("Food Type: " + foodType);
        System.out.println("Monthly Rent: " + convertedRent);
        System.out.println("Security Deposit: " + convertedDeposit);
        System.out.println("Sharing Count: " + convertedSharing);
        System.out.println("Has Wifi: " + convertedWifi);

        printWriter.println("PG Data and Images Processed..");
    }
}

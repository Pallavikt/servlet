package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/makeup",loadOnStartup = 1)

public class MakeUpServlet extends GenericServlet {
   public MakeUpServlet(){
       System.out.println("MakeUp Servlet Created");
   }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println();
        System.out.println("Service inside Makeup servlet..");

       String brand = servletRequest.getParameter("brand");
        String productName = servletRequest.getParameter("productName");
        String skinType = servletRequest.getParameter("skinType");
        String price = servletRequest.getParameter("price");
        String isWaterproof = servletRequest.getParameter("isWaterproof");
        String category = servletRequest.getParameter("category");
        String shade = servletRequest.getParameter("shade");
        String finish = servletRequest.getParameter("finish");
        String countryOfOrigin = servletRequest.getParameter("countryOfOrigin");
        String ingredients = servletRequest.getParameter("ingredients");
        String netWeightGrams = servletRequest.getParameter("netWeightGrams");
        String shelfLifeMonths = servletRequest.getParameter("shelfLifeMonths");
        String spfRating = servletRequest.getParameter("spfRating");
        String isCrueltyFree = servletRequest.getParameter("isCrueltyFree");
        String barcode = servletRequest.getParameter("barcode");

        int convertPrice = Integer.parseInt(price);
        boolean convertIsWaterproof = Boolean.parseBoolean(isWaterproof);
        int convertedWeight = Integer.parseInt(netWeightGrams);
        int convertedShelfLife = Integer.parseInt(shelfLifeMonths);
        float convertedSpf = Float.parseFloat(spfRating);
        boolean convertedIsCrueltyFree = Boolean.parseBoolean(isCrueltyFree);
        long convertedBarcode = Long.parseLong(barcode);

        System.out.println("Brand: "+brand);
        System.out.println("Product Name: "+ productName);
        System.out.println("Skin Type: "+ skinType);
        System.out.println("Price: "+ convertPrice);
        System.out.println("Water Proof: "+ convertIsWaterproof);
        System.out.println("Category: " + category);
        System.out.println("Shade: " + shade);
        System.out.println("Finish: " + finish);
        System.out.println("Country of Origin: " + countryOfOrigin);
        System.out.println("Ingredients: " + ingredients);
        System.out.println("Net Weight (g): " + convertedWeight);
        System.out.println("Shelf Life (Months): " + convertedShelfLife);
        System.out.println("SPF Rating: " + convertedSpf);
        System.out.println("Cruelty Free: " + convertedIsCrueltyFree);
        System.out.println("Barcode: " + convertedBarcode);

        PrintWriter printWriter = servletResponse.getWriter();
        if (convertPrice <= 0) {
            printWriter.println("Price must be greater than 0..");
        }
        if (convertedShelfLife <= 0) {
            printWriter.println("Shelf life must be at least 1 month..");
        }
            printWriter.println("Makeup Data Processed..");
    }
}
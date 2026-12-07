package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/saloon",loadOnStartup = 1)

public class SaloonServlet extends GenericServlet {

    public SaloonServlet(){
        System.out.println("Created SaloonServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside Saloon Servlet...");

        String customerName = servletRequest.getParameter("customerName");
        System.out.println("Customer Name: "+customerName);
        System.out.println("Age: "+servletRequest.getParameter("age"));
        System.out.println("Gender: "+servletRequest.getParameter("gender"));
        System.out.println("Phone Number: "+servletRequest.getParameter("phone"));
        System.out.println("Price: "+servletRequest.getParameter("price"));
        System.out.println("Payment Mode: "+servletRequest.getParameter("paymentMode"));
        System.out.println("Time Slot: "+servletRequest.getParameter("timeSlot"));
        System.out.println("Saloon Name: "+servletRequest.getParameter("saloonName"));
        System.out.println("Styling: "+servletRequest.getParameter("hairStyle"));
        System.out.println("Appointment Date: "+servletRequest.getParameter("appointmentDate"));

        HttpServletRequest httpReq = (HttpServletRequest) servletRequest;

        System.out.println();
        System.out.println("---Headers---");

        String location = httpReq.getHeader("xworkz");
        System.out.println("Location: "+location);
        System.out.println("Verification: "+httpReq.getHeader("Authorization"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Welcome to Saloon..!");
        writer.println("Data Processed Successfuly..");
    }
}

package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/feedback", loadOnStartup = 1)
public class FeedbackSurveyServlet extends GenericServlet {

    public FeedbackSurveyServlet() {
        System.out.println("FeedbackSurvey servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside FeedbackSurvey servlet");
        System.out.println("Your Name: " + servletRequest.getParameter("name"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Visit Date: " + servletRequest.getParameter("visitDate"));
        System.out.println("Service Rating: " + servletRequest.getParameter("rating"));
        System.out.println("Recommend Us: " + servletRequest.getParameter("recommend"));
        System.out.println("Ease of Use: " + servletRequest.getParameter("ease"));
        System.out.println("Favourite Feature: " + servletRequest.getParameter("feature"));
        System.out.println("Contact Time: " + servletRequest.getParameter("contactTime"));
        System.out.println("Website: " + servletRequest.getParameter("website"));
        System.out.println("Issue Category: " + servletRequest.getParameter("category"));
        System.out.println("Issue Resolved: " + servletRequest.getParameter("resolved"));
        System.out.println("Order ID: " + servletRequest.getParameter("orderId"));
        System.out.println("Choose Color: " + servletRequest.getParameter("color"));
        System.out.println("Comments: " + servletRequest.getParameter("comments"));

        servletResponse.getWriter().println("Feedback Form Data Submitted Successfully..!");
    }
}

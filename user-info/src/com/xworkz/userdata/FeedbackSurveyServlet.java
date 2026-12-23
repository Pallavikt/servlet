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
        System.out.println("FeedbackSurveyServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside FeedbackSurveyServlet");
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

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>FeedbackSurvey</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Feedback Survey Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

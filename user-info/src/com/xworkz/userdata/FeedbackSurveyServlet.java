package com.xworkz.userdata;

import com.xworkz.userdata.dto.FeedbackSurveyDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

@WebServlet(urlPatterns = "/feedback", loadOnStartup = 1)
public class FeedbackSurveyServlet extends GenericServlet {

    public FeedbackSurveyServlet() {
        System.out.println("FeedbackSurveyServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String fullName = servletRequest.getParameter("name");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawVisitDate = servletRequest.getParameter("visitDate");
        Date visitDate = (rawVisitDate != null && !rawVisitDate.trim().isEmpty()) ? Date.valueOf(rawVisitDate.trim()) : null;
        String rawRating = servletRequest.getParameter("rating");
        int serviceRating = (rawRating != null && !rawRating.trim().isEmpty()) ? Integer.parseInt(rawRating.trim()) : 0;
        String recommendUs = servletRequest.getParameter("recommend");
        String easeOfUse = servletRequest.getParameter("ease");
        String favouriteFeature = servletRequest.getParameter("feature");
        String rawContactTime = servletRequest.getParameter("contactTime");
        Time contactTime = (rawContactTime != null && !rawContactTime.trim().isEmpty())
                ? Time.valueOf(LocalTime.parse(rawContactTime.trim())) : null;
        String website = servletRequest.getParameter("website");
        String issueCategory = servletRequest.getParameter("category");
        String rawResolved = servletRequest.getParameter("resolved");
        boolean issueResolved = "true".equalsIgnoreCase(rawResolved) || "on".equalsIgnoreCase(rawResolved)
                || "yes".equalsIgnoreCase(rawResolved);
        String orderId = servletRequest.getParameter("orderId");
        String chooseColor = servletRequest.getParameter("color");
        String comments = servletRequest.getParameter("comments");

        System.out.println("Your Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Visit Date: " + visitDate);
        System.out.println("Service Rating: " + serviceRating);
        System.out.println("Recommend Us: " + recommendUs);
        System.out.println("Ease of Use: " + easeOfUse);
        System.out.println("Favourite Feature: " + favouriteFeature);
        System.out.println("Contact Time: " + contactTime);
        System.out.println("Website: " + website);
        System.out.println("Issue Category: " + issueCategory);
        System.out.println("Issue Resolved: " + issueResolved);
        System.out.println("Order ID: " + orderId);
        System.out.println("Choose Color: " + chooseColor);
        System.out.println("Comments: " + comments);

        FeedbackSurveyDto feedbackDto = new FeedbackSurveyDto();
        feedbackDto.setName(fullName);
        feedbackDto.setEmail(email);
        feedbackDto.setMobile(mobileNo);
        feedbackDto.setVisitDate(visitDate);
        feedbackDto.setRating(serviceRating);
        feedbackDto.setRecommend(recommendUs);
        feedbackDto.setEase(easeOfUse);
        feedbackDto.setFeature(favouriteFeature);
        feedbackDto.setContactTime(contactTime);
        feedbackDto.setWebsite(website);
        feedbackDto.setCategory(issueCategory);
        feedbackDto.setResolved(issueResolved);
        feedbackDto.setOrderId(orderId);
        feedbackDto.setColor(chooseColor);
        feedbackDto.setComments(comments);

        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(feedbackDto);
        System.out.println("Save Result: " + save);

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

package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    public JobApplicationServlet() {
        System.out.println("JobApplication servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside JobApplication servlet");
        System.out.println("First Name: " + servletRequest.getParameter("firstName"));
        System.out.println("Last Name: " + servletRequest.getParameter("lastName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Date of Birth: " + servletRequest.getParameter("dob"));
        System.out.println("Gender: " + servletRequest.getParameter("gender"));
        System.out.println("Qualification: " + servletRequest.getParameter("qualification"));
        System.out.println("Graduation Year: " + servletRequest.getParameter("graduationYear"));
        System.out.println("Applying For: " + servletRequest.getParameter("position"));
        System.out.println("Experience: " + servletRequest.getParameter("experience"));
        System.out.println("Expected Salary: " + servletRequest.getParameter("expectedSalary"));
        System.out.println("Available From: " + servletRequest.getParameter("availableDate"));
        System.out.println("Portfolio URL: " + servletRequest.getParameter("portfolio"));
        System.out.println("Upload Resume: " + servletRequest.getParameter("resume"));
        System.out.println("Cover Letter: " + servletRequest.getParameter("coverLetter"));

        servletResponse.getWriter().println("Job Application Data Submitted Successfully..!");
    }
}

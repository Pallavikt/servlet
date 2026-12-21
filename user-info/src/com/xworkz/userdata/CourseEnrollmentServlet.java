package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/course", loadOnStartup = 1)
public class CourseEnrollmentServlet extends GenericServlet {

    public CourseEnrollmentServlet() {
        System.out.println("CourseEnrollment servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside CourseEnrollment servlet");
        System.out.println("Full Name: " + servletRequest.getParameter("name"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Course: " + servletRequest.getParameter("course"));
        System.out.println("Qualification: " + servletRequest.getParameter("qualification"));
        System.out.println("Graduation Year: " + servletRequest.getParameter("year"));
        System.out.println("Start Date: " + servletRequest.getParameter("startDate"));
        System.out.println("Learning Mode: " + servletRequest.getParameter("mode"));
        System.out.println("Class Time: " + servletRequest.getParameter("classTime"));
        System.out.println("Skill Level: " + servletRequest.getParameter("level"));
        System.out.println("LinkedIn URL: " + servletRequest.getParameter("linkedin"));
        System.out.println("GitHub URL: " + servletRequest.getParameter("github"));
        System.out.println("Hours Per Week: " + servletRequest.getParameter("hours"));
        System.out.println("Agree to Terms: " + servletRequest.getParameter("terms"));
        System.out.println("Topics to Learn: " + servletRequest.getParameter("topics"));

        servletResponse.getWriter().println("Course Enrollment Data Submitted Successfully..!");
    }
}

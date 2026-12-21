package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/userProfile", loadOnStartup = 1)
public class UserProfileServlet extends GenericServlet {

    public UserProfileServlet() {
        System.out.println("UserProfile servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside UserProfile servlet");
        System.out.println("First Name: " + servletRequest.getParameter("firstName"));
        System.out.println("Last Name: " + servletRequest.getParameter("lastName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Phone No: " + servletRequest.getParameter("mobile"));
        System.out.println("Alt Phone No: " + servletRequest.getParameter("altMobile"));
        System.out.println("Age: " + servletRequest.getParameter("age"));
        System.out.println("Gender: " + servletRequest.getParameter("gender"));
        System.out.println("DOB: " + servletRequest.getParameter("dob"));
        System.out.println("Nationality: " + servletRequest.getParameter("nationality"));
        System.out.println("Blood Group: " + servletRequest.getParameter("bloodGroup"));
        System.out.println("Marital Status: " + servletRequest.getParameter("maritalStatus"));
        System.out.println("Occupation: " + servletRequest.getParameter("occupation"));
        System.out.println("Annual Income: " + servletRequest.getParameter("income"));
        System.out.println("Website: " + servletRequest.getParameter("website"));
        System.out.println("Comment: " + servletRequest.getParameter("comment"));

        servletResponse.getWriter().println("User Info Data Submitted Successfully..!");
    }
}

package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/library", loadOnStartup = 1)
public class LibraryMembershipServlet extends GenericServlet {

    public LibraryMembershipServlet() {
        System.out.println("LibraryMembership servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside LibraryMembership servlet");
        System.out.println("Full Name: " + servletRequest.getParameter("name"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Date of Birth: " + servletRequest.getParameter("dob"));
        System.out.println("Address: " + servletRequest.getParameter("address"));
        System.out.println("City: " + servletRequest.getParameter("city"));
        System.out.println("PIN Code: " + servletRequest.getParameter("pincode"));
        System.out.println("Membership Type: " + servletRequest.getParameter("membership"));
        System.out.println("Occupation: " + servletRequest.getParameter("occupation"));
        System.out.println("Institution: " + servletRequest.getParameter("institution"));
        System.out.println("Joining Date: " + servletRequest.getParameter("joinDate"));
        System.out.println("Books Per Month: " + servletRequest.getParameter("books"));
        System.out.println("Favourite Genre: " + servletRequest.getParameter("genre"));
        System.out.println("Website: " + servletRequest.getParameter("website"));
        System.out.println("Receive Updates: " + servletRequest.getParameter("updates"));

        servletResponse.getWriter().println("Library Membership Data Submitted Successfully..!");
    }
}

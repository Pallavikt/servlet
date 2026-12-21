package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/user", loadOnStartup = 1)
public class UserServlet extends GenericServlet {

    public UserServlet() {
        System.out.println("User servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside user servlet");
        System.out.println("First Name: " + servletRequest.getParameter("firstName"));
        System.out.println("Last Name: " + servletRequest.getParameter("lastName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Phone No: " + servletRequest.getParameter("mobile"));
        System.out.println("Comment: " + servletRequest.getParameter("comment"));

        servletResponse.getWriter().println("User Data Submitted Successfully..!");
    }
}

package com.xworkx.servlet.garage;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/gear", loadOnStartup = 5)
public class GearServlet extends GenericServlet {

    public GearServlet() {
        System.out.println("Created GearServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside GearServlet..");
    }
}
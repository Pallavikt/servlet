package com.xworkx.servlet.garage;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/battery", loadOnStartup = 1)
public class BatteryServlet extends GenericServlet {

    public BatteryServlet() {
        System.out.println("Created BatteryServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside BatteryServlet..");
    }

}
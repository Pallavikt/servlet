package com.xworkx.servlet.garage;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/clutch", loadOnStartup = 4)
public class ClutchServlet extends GenericServlet {

    public ClutchServlet() {
        System.out.println("Created ClutchServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside ClutchServlet..");
    }
}
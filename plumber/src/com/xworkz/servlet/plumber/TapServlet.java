package com.xworkz.servlet.plumber;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/tap", loadOnStartup = 1)

public class TapServlet extends GenericServlet {

    public TapServlet(){
        System.out.println("Created TapServlet");
    }


    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside TapServlet..");
    }
}

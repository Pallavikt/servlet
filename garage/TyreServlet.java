package com.xworkx.servlet.garage;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/tyre", loadOnStartup = 6)
public class TyreServlet extends GenericServlet {

    public TyreServlet() {
        System.out.println("Created TyreServlet");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside TyreServlet..");
    }
}
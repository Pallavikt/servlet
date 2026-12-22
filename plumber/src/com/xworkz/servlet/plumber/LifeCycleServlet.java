package com.xworkz.servlet.plumber;

import javax.servlet.*;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/lifeCycle",loadOnStartup = 1,initParams = @WebInitParam(name = "user", value = "root"))
public class LifeCycleServlet implements Servlet {
    String user;

    public LifeCycleServlet(){
        System.out.println("Created LifeCycleServlet");
    }


    @Override
    public void init(ServletConfig servletConfig) throws ServletException {
        this.user = servletConfig.getInitParameter("user");
        System.out.println("initializing a variable in init method --> "+user);
    }

    @Override
    public ServletConfig getServletConfig() {
        return null;
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside LifeCycleServlet..");
    }

    @Override
    public String getServletInfo() {
        return "";
    }

    @Override
    public void destroy() {
        System.out.println("Running Destroy method..");
    }
}

package com.xworkz.parameterrequest;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/paint",loadOnStartup = 1)

public class PaintServlet extends GenericServlet {

    public PaintServlet(){
        System.out.println("Paint Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside Paint servlet..");

        System.out.println(servletRequest.getParameter("brand"));
        System.out.println(servletRequest.getParameter("colorName"));
        System.out.println(servletRequest.getParameter("hexCode"));
        System.out.println(servletRequest.getParameter("finishType"));
        System.out.println(servletRequest.getParameter("volumeLiters"));
        System.out.println(servletRequest.getParameter("baseType"));
        System.out.println(servletRequest.getParameter("isWashable"));
        System.out.println(servletRequest.getParameter("dryingTimeMins"));
        System.out.println(servletRequest.getParameter("price"));
        System.out.println(servletRequest.getParameter("usageArea"));

        System.out.println();
        System.out.println("--Headers--");

        HttpServletRequest httpServletRequest= (HttpServletRequest) servletRequest;
        System.out.println(httpServletRequest.getHeader("Store-Code"));
        System.out.println(httpServletRequest.getHeader("Batch-ID"));

        PrintWriter writer = servletResponse.getWriter();
        writer.println("Data saved Successfully..");
    }
}

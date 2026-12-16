package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@WebServlet(urlPatterns = "/read-file", loadOnStartup = 8)
public class SingleFileReadServlet extends GenericServlet {
    public SingleFileReadServlet() {
        System.out.println("SingleFileRead Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        String fileName = servletRequest.getParameter("fileName");

        File file = new File("C:\\uploads\\" + fileName);
        if (!file.exists()) {
            servletResponse.getWriter().println("File not found..");
            return;
        }

        Files.copy(file.toPath(), servletResponse.getOutputStream());
        System.out.println("Sent File: " + fileName);
    }
}
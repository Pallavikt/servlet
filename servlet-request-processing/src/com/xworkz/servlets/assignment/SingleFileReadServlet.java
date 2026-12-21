package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/read-file", loadOnStartup = 8)
public class SingleFileReadServlet extends GenericServlet {

    public SingleFileReadServlet() {
        System.out.println("SingleFileRead Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String fileName = servletRequest.getParameter("fileName");

        if (fileName == null || fileName.trim().isEmpty()) {
            servletResponse.getWriter().println("Please provide a fileName parameter..");
            return;
        }

        Path filePath = Paths.get("C:\\uploads\\", fileName);
        if (!Files.exists(filePath)) {
            servletResponse.getWriter().println("File not found: " + fileName);
            return;
        }

        HttpServletResponse response = (HttpServletResponse) servletResponse;
        response.setContentType("application/octet-stream");
        response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "\"");

        Files.copy(filePath, response.getOutputStream());
        System.out.println("Sent File: " + fileName);
    }
}

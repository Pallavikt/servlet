package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/course", loadOnStartup = 1)
public class CourseEnrollmentServlet extends GenericServlet {

    public CourseEnrollmentServlet() {
        System.out.println("CourseEnrollment servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside CourseEnrollment servlet");
        System.out.println("Full Name: " + servletRequest.getParameter("name"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Course: " + servletRequest.getParameter("course"));
        System.out.println("Qualification: " + servletRequest.getParameter("qualification"));
        System.out.println("Graduation Year: " + servletRequest.getParameter("year"));
        System.out.println("Start Date: " + servletRequest.getParameter("startDate"));
        System.out.println("Learning Mode: " + servletRequest.getParameter("mode"));
        System.out.println("Class Time: " + servletRequest.getParameter("classTime"));
        System.out.println("Skill Level: " + servletRequest.getParameter("level"));
        System.out.println("LinkedIn URL: " + servletRequest.getParameter("linkedin"));
        System.out.println("GitHub URL: " + servletRequest.getParameter("github"));
        System.out.println("Hours Per Week: " + servletRequest.getParameter("hours"));
        System.out.println("Agree to Terms: " + servletRequest.getParameter("terms"));
        System.out.println("Topics to Learn: " + servletRequest.getParameter("topics"));

        HttpServletRequest req = (HttpServletRequest) servletRequest;
        Part filePart = req.getPart("file");

        if (filePart != null && filePart.getSize() > 0) {
            String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();
            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg") || lower.endsWith(".txt")
                    || lower.endsWith(".pdf") || lower.endsWith(".docx"))) {
                servletResponse.getWriter().println("Invalid file! Only JPEG, TXT, PDF, and DOCX allowed.");
                return;
            }

            File uploadDir = new File("C:/uploads");
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            filePart.write(uploadDir.getAbsolutePath() + File.separator + fileName);
            System.out.println("Uploaded File: " + fileName);
        }


        servletResponse.getWriter().println("Course Enrollment Data Submitted Successfully..!");
    }
}
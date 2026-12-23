package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@MultipartConfig
@WebServlet(urlPatterns = "/course", loadOnStartup = 1)
public class CourseEnrollmentServlet extends GenericServlet {

    public CourseEnrollmentServlet() {
        System.out.println("CourseEnrollment servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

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

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("file");

        System.out.println("Upload Marks: " +
                (filePart != null ? filePart.getSubmittedFileName() : "No file selected"));

        if (filePart != null && filePart.getSize() > 0) {

            String fileName = Paths.get(filePart.getSubmittedFileName())
                    .getFileName().toString();

            String lower = fileName.toLowerCase();

            if (!(lower.endsWith(".jpeg") || lower.endsWith(".jpg")
                    || lower.endsWith(".txt") || lower.endsWith(".pdf")
                    || lower.endsWith(".docx"))) {

                servletResponse.getWriter().println(
                        "<!DOCTYPE html>" +
                                "<html>" +
                                "<head>" +
                                "<title>Invalid File</title>" +
                                "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                                "</head>" +
                                "<body class='bg-light'>" +
                                "<div class='container mt-5'>" +
                                "<div class='alert alert-danger text-center'>" +
                                "<h4>Invalid File!</h4>" +
                                "<p>Only JPEG, JPG, TXT, PDF, and DOCX files are allowed.</p>" +
                                "<a href='javascript:history.back()' class='btn btn-danger'>Go Back</a>" +
                                "</div>" +
                                "</div>" +
                                "</body>" +
                                "</html>"
                );
                return;
            }

            File upldir = new File("C:/uploads");

            if (!upldir.exists()) {
                upldir.mkdirs();
            }

            Path destination = new File(upldir, fileName).toPath();

            try (InputStream inputStream = filePart.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            System.out.println("Uploaded File: " + destination.toAbsolutePath());
        }

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Course Enrollment</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Course Enrollment Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}
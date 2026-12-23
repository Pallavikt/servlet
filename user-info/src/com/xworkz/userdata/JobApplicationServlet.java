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
@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    public JobApplicationServlet() {
        System.out.println("JobApplication servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside JobApplication servlet");

        System.out.println("First Name: " + servletRequest.getParameter("firstName"));
        System.out.println("Last Name: " + servletRequest.getParameter("lastName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Date of Birth: " + servletRequest.getParameter("dob"));
        System.out.println("Gender: " + servletRequest.getParameter("gender"));
        System.out.println("Qualification: " + servletRequest.getParameter("qualification"));
        System.out.println("Graduation Year: " + servletRequest.getParameter("graduationYear"));
        System.out.println("Applying For: " + servletRequest.getParameter("position"));
        System.out.println("Experience: " + servletRequest.getParameter("experience"));
        System.out.println("Expected Salary: " + servletRequest.getParameter("expectedSalary"));
        System.out.println("Available From: " + servletRequest.getParameter("availableDate"));
        System.out.println("Portfolio URL: " + servletRequest.getParameter("portfolio"));
        System.out.println("Cover Letter: " + servletRequest.getParameter("coverLetter"));

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("resumeFile");

        System.out.println("Resume: " +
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

            System.out.println("Uploaded Resume: " + destination.toAbsolutePath());
        }

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Job Application</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Job Application Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}
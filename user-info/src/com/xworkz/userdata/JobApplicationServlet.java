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

@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {

    public JobApplicationServlet() {
        System.out.println("JobApplication servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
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
        System.out.println("Upload Resume: " + servletRequest.getParameter("resume"));
        System.out.println("Cover Letter: " + servletRequest.getParameter("coverLetter"));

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


        servletResponse.getWriter().println("Job Application Data Submitted Successfully..!");
    }
}

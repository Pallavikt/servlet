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

@WebServlet(urlPatterns = "/userProfile", loadOnStartup = 1)
public class UserProfileServlet extends GenericServlet {

    public UserProfileServlet() {
        System.out.println("UserProfile servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside UserProfile servlet");
        System.out.println("First Name: " + servletRequest.getParameter("firstName"));
        System.out.println("Last Name: " + servletRequest.getParameter("lastName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Phone No: " + servletRequest.getParameter("mobile"));
        System.out.println("Alt Phone No: " + servletRequest.getParameter("altMobile"));
        System.out.println("Age: " + servletRequest.getParameter("age"));
        System.out.println("Gender: " + servletRequest.getParameter("gender"));
        System.out.println("DOB: " + servletRequest.getParameter("dob"));
        System.out.println("Nationality: " + servletRequest.getParameter("nationality"));
        System.out.println("Blood Group: " + servletRequest.getParameter("bloodGroup"));
        System.out.println("Marital Status: " + servletRequest.getParameter("maritalStatus"));
        System.out.println("Occupation: " + servletRequest.getParameter("occupation"));
        System.out.println("Annual Income: " + servletRequest.getParameter("income"));
        System.out.println("Website: " + servletRequest.getParameter("website"));
        System.out.println("Comment: " + servletRequest.getParameter("comment"));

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

        servletResponse.getWriter().println("User Info Data Submitted Successfully..!");
    }
}

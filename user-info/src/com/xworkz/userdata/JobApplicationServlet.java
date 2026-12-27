package com.xworkz.userdata;

import com.xworkz.userdata.dto.JobApplicationDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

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
import java.sql.Date;

@MultipartConfig
@WebServlet(urlPatterns = "/job", loadOnStartup = 1)
public class JobApplicationServlet extends GenericServlet {
    JobApplicationDto jobDto = new JobApplicationDto();

    public JobApplicationServlet() {
        System.out.println("JobApplication servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside JobApplication servlet");

        String firstName = servletRequest.getParameter("firstName");
        String lastName = servletRequest.getParameter("lastName");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawDob = servletRequest.getParameter("dob");
        Date dob = (rawDob != null && !rawDob.trim().isEmpty()) ? Date.valueOf(rawDob.trim()) : null;
        String gender = servletRequest.getParameter("gender");
        String qualification = servletRequest.getParameter("qualification");
        String rawGradYear = servletRequest.getParameter("graduationYear");
        int graduationYear = (rawGradYear != null && !rawGradYear.trim().isEmpty()) ? Integer.parseInt(rawGradYear.trim()) : 0;
        String position = servletRequest.getParameter("position");
        String experience = servletRequest.getParameter("experience");
        String rawSalary = servletRequest.getParameter("expectedSalary");
        double expectedSalary = (rawSalary != null && !rawSalary.trim().isEmpty()) ? Double.parseDouble(rawSalary.trim()) : 0.0;
        String rawAvailableDate = servletRequest.getParameter("availableDate");
        Date availableDate = (rawAvailableDate != null && !rawAvailableDate.trim().isEmpty()) ? Date.valueOf(rawAvailableDate.trim()) : null;
        String portfolioUrl = servletRequest.getParameter("portfolio");
        String coverLetter = servletRequest.getParameter("coverLetter");

        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Gender: " + gender);
        System.out.println("Qualification: " + qualification);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Applying For: " + position);
        System.out.println("Experience: " + experience);
        System.out.println("Expected Salary: " + expectedSalary);
        System.out.println("Available From: " + availableDate);
        System.out.println("Portfolio URL: " + portfolioUrl);
        System.out.println("Cover Letter: " + coverLetter);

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

            String filePath = "c:/uploads/"+fileName;
            Path destination = new File(upldir, fileName).toPath();

            try (InputStream inputStream = filePart.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            System.out.println("Uploaded Resume: " + destination.toAbsolutePath());

            jobDto.setFirstName(firstName);
            jobDto.setLastName(lastName);
            jobDto.setEmail(email);
            jobDto.setMobile(mobileNo);
            jobDto.setDob(dob);
            jobDto.setGender(gender);
            jobDto.setQualification(qualification);
            jobDto.setGraduationYear(graduationYear);
            jobDto.setPosition(position);
            jobDto.setExperience(experience);
            jobDto.setExpectedSalary(expectedSalary);
            jobDto.setAvailableDate(availableDate);
            jobDto.setPortfolio(portfolioUrl);
            jobDto.setCoverLetter(coverLetter);
            jobDto.setResumeFileName(filePath);

            UserService userService = new UserServiceImpl();
            String save = userService.validateAndSave(jobDto);
            System.out.println("Save Result: " + save);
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
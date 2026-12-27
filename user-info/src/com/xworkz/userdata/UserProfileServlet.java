package com.xworkz.userdata;

import com.xworkz.userdata.dto.UserProfileDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.io.File;
import java.nio.file.Paths;
import java.sql.Date;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

@MultipartConfig
@WebServlet(urlPatterns = "/userProfile", loadOnStartup = 1)
public class UserProfileServlet extends GenericServlet {
    UserProfileDto profileDto = new UserProfileDto();

    public UserProfileServlet() {
        System.out.println("UserProfileServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String firstName = servletRequest.getParameter("firstName");
        String lastName = servletRequest.getParameter("lastName");
        String email = servletRequest.getParameter("email");

        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawAltMobile = servletRequest.getParameter("altMobile");
        long altMobileNo = (rawAltMobile != null && !rawAltMobile.trim().isEmpty()) ? Long.parseLong(rawAltMobile.trim()) : 0L;
        String rawAge = servletRequest.getParameter("age");
        int age = (rawAge != null && !rawAge.trim().isEmpty()) ? Integer.parseInt(rawAge.trim()) : 0;
        String gender = servletRequest.getParameter("gender");
        String rawDob = servletRequest.getParameter("dob");
        Date dob = (rawDob != null && !rawDob.trim().isEmpty()) ? Date.valueOf(rawDob.trim()) : null;
        String nationality = servletRequest.getParameter("nationality");
        String bloodGroup = servletRequest.getParameter("bloodGroup");
        String maritalStatus = servletRequest.getParameter("maritalStatus");
        String occupation = servletRequest.getParameter("occupation");
        String rawIncome = servletRequest.getParameter("income");
        double annualIncome = (rawIncome != null && !rawIncome.trim().isEmpty()) ? Double.parseDouble(rawIncome.trim()) : 0.0;
        String website = servletRequest.getParameter("website");
        String comment = servletRequest.getParameter("comment");

        System.out.println("First Name: " + firstName);
        System.out.println("Last Name: " + lastName);
        System.out.println("Email: " + email);
        System.out.println("Phone No: " + mobileNo);
        System.out.println("Alt Phone No: " + altMobileNo);
        System.out.println("Age: " + age);
        System.out.println("Gender: " + gender);
        System.out.println("DOB: " + dob);
        System.out.println("Nationality: " + nationality);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Marital Status: " + maritalStatus);
        System.out.println("Occupation: " + occupation);
        System.out.println("Annual Income: " + annualIncome);
        System.out.println("Website: " + website);
        System.out.println("Comment: " + comment);

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        Part filePart = httpServletRequest.getPart("file");

        System.out.println("Upload Profile Document: " +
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
                upldir.mkdir();
            }

            String filePath = "c:/uploads/"+fileName;
            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);

            profileDto.setFirstName(firstName);
            profileDto.setLastName(lastName);
            profileDto.setEmail(email);
            profileDto.setMobile(mobileNo);
            profileDto.setAltMobile(altMobileNo);
            profileDto.setAge(age);
            profileDto.setGender(gender);
            profileDto.setDob(dob);
            profileDto.setNationality(nationality);
            profileDto.setBloodGroup(bloodGroup);
            profileDto.setMaritalStatus(maritalStatus);
            profileDto.setOccupation(occupation);
            profileDto.setIncome(annualIncome);
            profileDto.setWebsite(website);
            profileDto.setComment(comment);
            profileDto.setFileName(filePath);

            UserService userService = new UserServiceImpl();
            String save = userService.validateAndSave(profileDto);
            System.out.println("Save Result: " + save);
        }

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>UserProfile</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>User Profile Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

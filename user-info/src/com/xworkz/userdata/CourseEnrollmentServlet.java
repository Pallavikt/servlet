package com.xworkz.userdata;

import com.xworkz.userdata.dto.CourseEnrollmentDto;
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
import java.sql.Time;
import java.time.LocalTime;

@MultipartConfig
@WebServlet(urlPatterns = "/course", loadOnStartup = 1)
public class CourseEnrollmentServlet extends GenericServlet {

    CourseEnrollmentDto courseEnrollmentDto = new CourseEnrollmentDto();

    public CourseEnrollmentServlet() {
        System.out.println("CourseEnrollment servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        System.out.println("Service inside CourseEnrollment servlet");

        String fullName = servletRequest.getParameter("name");
       String email = servletRequest.getParameter("email");
        long mobileNo = Long.parseLong(servletRequest.getParameter("mobile"));
        String course = servletRequest.getParameter("course");
        String qualification = servletRequest.getParameter("qualification");
        int graduationYear = Integer.parseInt(servletRequest.getParameter("year"));
        String rawStartDate = servletRequest.getParameter("startDate");
        Date startDate = (rawStartDate != null && !rawStartDate.trim().isEmpty())
                ? Date.valueOf(rawStartDate.trim())
                : null;
        String learningMode = servletRequest.getParameter("mode");
        String rawTime = servletRequest.getParameter("classTime");
        Time classTime = (rawTime != null && !rawTime.isEmpty())
                ? Time.valueOf(LocalTime.parse(rawTime))
                : null;
        String sillLevel = servletRequest.getParameter("level");
        String linkedInURL = servletRequest.getParameter("linkedin");
        String githubURL = servletRequest.getParameter("github");
        int hoursPerWeek = Integer.parseInt(servletRequest.getParameter("hours"));
        boolean agreeToTerms = Boolean.parseBoolean(servletRequest.getParameter("terms"));
        String topicsToLearn = servletRequest.getParameter("topics");

        System.out.println("Full Name: " +fullName);
        System.out.println("Email: "+email);
        System.out.println("Mobile No: " +mobileNo);
        System.out.println("Course: " + course);
        System.out.println("Qualification: " + qualification);
        System.out.println("Graduation Year: " + graduationYear);
        System.out.println("Start Date: " + startDate);
        System.out.println("Learning Mode: " + learningMode);
        System.out.println("Class Time: " + classTime);
        System.out.println("Skill Level: " + sillLevel);
        System.out.println("LinkedIn URL: " + linkedInURL);
        System.out.println("GitHub URL: " +githubURL );
        System.out.println("Hours Per Week: " + hoursPerWeek);
        System.out.println("Agree to Terms: " + agreeToTerms);
        System.out.println("Topics to Learn: " + topicsToLearn);

        courseEnrollmentDto.setFullName(fullName);
        courseEnrollmentDto.setEmail(email);
        courseEnrollmentDto.setPhoneNo(mobileNo);
        courseEnrollmentDto.setCourse(course);
        courseEnrollmentDto.setQualification(qualification);
        courseEnrollmentDto.setGraduationYear(graduationYear);
        courseEnrollmentDto.setStartDate(startDate);
        courseEnrollmentDto.setLearningMode(learningMode);
        courseEnrollmentDto.setClassTime(classTime);
        courseEnrollmentDto.setSkillLevel(sillLevel);
        courseEnrollmentDto.setLinkedInURL(linkedInURL);
        courseEnrollmentDto.setGitHubURL(githubURL);
        courseEnrollmentDto.setHoursPerWeek(hoursPerWeek);
        courseEnrollmentDto.setAgreeToTerms(agreeToTerms);
        courseEnrollmentDto.setTopicsToLearn(topicsToLearn);
//file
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

            String fileaPath = null;

            File upldir = new File("C:/uploads");
            if (!upldir.exists()) {
                upldir.mkdirs();
            }

            fileaPath = "c:/uploads/" + fileName; //+System.currentTimeMillis()
            courseEnrollmentDto.setMarks(fileaPath);

            Path destination = new File(upldir, fileName).toPath();

            try (InputStream inputStream = filePart.getInputStream()) {
                Files.copy(inputStream, destination, StandardCopyOption.REPLACE_EXISTING);
            }

            System.out.println("Uploaded File: " + destination.toAbsolutePath());
        }


        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(courseEnrollmentDto);
        System.out.println("Save Result: " + save);

        boolean isSuccess = save != null && save.contains("Successfully");

        String title = isSuccess ? "Success!" : "Validation Error!";
        String alertClass = isSuccess ? "alert-success" : "alert-danger";

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Course Enrollment Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2>" + title + "</h2>" +
                        "<div class='alert " + alertClass + " mt-4' role='alert'>" +
                        save +
                        "</div>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div>" +
                        "</div>" +
                        "</div>" +
                        "</body>" +
                        "</html>"
        );
    }
}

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
import java.nio.file.Paths;

@MultipartConfig
@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
public class VehicleRegistrationServlet extends GenericServlet {

    public VehicleRegistrationServlet() {
        System.out.println("VehicleRegistration servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        servletRequest.setCharacterEncoding("UTF-8");
        servletResponse.setContentType("text/html;charset=UTF-8");

        System.out.println("Service inside VehicleRegistration servlet");

        System.out.println("Owner Name: " + servletRequest.getParameter("ownerName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Vehicle Number: " + servletRequest.getParameter("vehicleNumber"));
        System.out.println("Vehicle Make: " + servletRequest.getParameter("make"));
        System.out.println("Vehicle Model: " + servletRequest.getParameter("model"));
        System.out.println("Vehicle Type: " + servletRequest.getParameter("vehicleType"));
        System.out.println("Fuel Type: " + servletRequest.getParameter("fuelType"));
        System.out.println("Manufacturing Year: " + servletRequest.getParameter("year"));
        System.out.println("Purchase Date: " + servletRequest.getParameter("purchaseDate"));
        System.out.println("Engine Number: " + servletRequest.getParameter("engineNumber"));
        System.out.println("Chassis Number: " + servletRequest.getParameter("chassisNumber"));
        System.out.println("Insurance Expiry: " + servletRequest.getParameter("insuranceExpiry"));

        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;

        Part filePart = httpServletRequest.getPart("file");

        System.out.println("Vehicle Photo: " +
                (filePart != null ? filePart.getSubmittedFileName() : "No file selected"));

        System.out.println("Additional Notes: " + servletRequest.getParameter("notes"));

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

            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);
        }

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>Vehicle Registration</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +

                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Vehicle Registration Data Submitted Successfully..!</p>" +

                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}

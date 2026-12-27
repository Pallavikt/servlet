
package com.xworkz.userdata;

import com.xworkz.userdata.dto.VehicleRegistrationDto;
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
import java.nio.file.Paths;
import java.sql.Date;

@MultipartConfig
@WebServlet(urlPatterns = "/vehicle", loadOnStartup = 1)
public class VehicleRegistrationServlet extends GenericServlet {
    VehicleRegistrationDto vehicleDto = new VehicleRegistrationDto();

    public VehicleRegistrationServlet() {
        System.out.println("VehicleRegistration servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        servletRequest.setCharacterEncoding("UTF-8");
        servletResponse.setContentType("text/html;charset=UTF-8");

        System.out.println("Service inside VehicleRegistration servlet");

        String ownerName = servletRequest.getParameter("ownerName");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String vehicleNumber = servletRequest.getParameter("vehicleNumber");
        String make = servletRequest.getParameter("make");
        String model = servletRequest.getParameter("model");
        String vehicleType = servletRequest.getParameter("vehicleType");
        String fuelType = servletRequest.getParameter("fuelType");
        String rawYear = servletRequest.getParameter("year");
        int manufacturingYear = (rawYear != null && !rawYear.trim().isEmpty()) ? Integer.parseInt(rawYear.trim()) : 0;
        String rawPurchaseDate = servletRequest.getParameter("purchaseDate");
        Date purchaseDate = (rawPurchaseDate != null && !rawPurchaseDate.trim().isEmpty())
                ? Date.valueOf(rawPurchaseDate.trim()) : null;
        String engineNumber = servletRequest.getParameter("engineNumber");
        String chassisNumber = servletRequest.getParameter("chassisNumber");
        String rawInsuranceExpiry = servletRequest.getParameter("insuranceExpiry");
        Date insuranceExpiry = (rawInsuranceExpiry != null && !rawInsuranceExpiry.trim().isEmpty())
                ? Date.valueOf(rawInsuranceExpiry.trim()) : null;
        String notes = servletRequest.getParameter("notes");

        System.out.println("Owner Name: " + ownerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Vehicle Number: " + vehicleNumber);
        System.out.println("Vehicle Make: " + make);
        System.out.println("Vehicle Model: " + model);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Fuel Type: " + fuelType);
        System.out.println("Manufacturing Year: " + manufacturingYear);
        System.out.println("Purchase Date: " + purchaseDate);
        System.out.println("Engine Number: " + engineNumber);
        System.out.println("Chassis Number: " + chassisNumber);
        System.out.println("Insurance Expiry: " + insuranceExpiry);
        System.out.println("Additional Notes: " + notes);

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

            String filePath = "c:/uploads/"+fileName;
            filePart.write(upldir.getAbsolutePath() + File.separator + fileName);

            System.out.println("Uploaded File: " + fileName);

            vehicleDto.setOwnerName(ownerName);
            vehicleDto.setEmail(email);
            vehicleDto.setMobile(mobileNo);
            vehicleDto.setVehicleNumber(vehicleNumber);
            vehicleDto.setMake(make);
            vehicleDto.setModel(model);
            vehicleDto.setVehicleType(vehicleType);
            vehicleDto.setFuelType(fuelType);
            vehicleDto.setYear(manufacturingYear);
            vehicleDto.setPurchaseDate(purchaseDate);
            vehicleDto.setEngineNumber(engineNumber);
            vehicleDto.setChassisNumber(chassisNumber);
            vehicleDto.setInsuranceExpiry(insuranceExpiry);
            vehicleDto.setFileName(filePath);
            vehicleDto.setNotes(notes);

            UserService userService = new UserServiceImpl();
            String save = userService.validateAndSave(vehicleDto);
            System.out.println("Save Result: " + save);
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

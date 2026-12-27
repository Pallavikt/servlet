package com.xworkz.userdata;

import com.xworkz.userdata.dto.LibraryMembershipDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;

@WebServlet(urlPatterns = "/library", loadOnStartup = 1)
public class LibraryMembershipServlet extends GenericServlet {
    LibraryMembershipDto libraryDto = new LibraryMembershipDto();

    public LibraryMembershipServlet() {
        System.out.println("LibraryMembershipServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String fullName = servletRequest.getParameter("name");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String rawDob = servletRequest.getParameter("dob");
        Date dob = (rawDob != null && !rawDob.trim().isEmpty()) ? Date.valueOf(rawDob.trim()) : null;
        String address = servletRequest.getParameter("address");
        String city = servletRequest.getParameter("city");
        String rawPincode = servletRequest.getParameter("pincode");
        int pinCode = (rawPincode != null && !rawPincode.trim().isEmpty()) ? Integer.parseInt(rawPincode.trim()) : 0;
        String membershipType = servletRequest.getParameter("membership");
        String occupation = servletRequest.getParameter("occupation");
        String institution = servletRequest.getParameter("institution");
        String rawJoinDate = servletRequest.getParameter("joinDate");
        Date joiningDate = (rawJoinDate != null && !rawJoinDate.trim().isEmpty()) ? Date.valueOf(rawJoinDate.trim()) : null;
        String rawBooks = servletRequest.getParameter("books");
        int booksPerMonth = (rawBooks != null && !rawBooks.trim().isEmpty()) ? Integer.parseInt(rawBooks.trim()) : 0;
        String favouriteGenre = servletRequest.getParameter("genre");
        String website = servletRequest.getParameter("website");
        String rawUpdates = servletRequest.getParameter("updates");
        boolean receiveUpdates = "true".equalsIgnoreCase(rawUpdates) || "on".equalsIgnoreCase(rawUpdates);

        System.out.println("Full Name: " + fullName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Address: " + address);
        System.out.println("City: " + city);
        System.out.println("PIN Code: " + pinCode);
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Occupation: " + occupation);
        System.out.println("Institution: " + institution);
        System.out.println("Joining Date: " + joiningDate);
        System.out.println("Books Per Month: " + booksPerMonth);
        System.out.println("Favourite Genre: " + favouriteGenre);
        System.out.println("Website: " + website);
        System.out.println("Receive Updates: " + receiveUpdates);

        libraryDto.setName(fullName);
        libraryDto.setEmail(email);
        libraryDto.setMobile(mobileNo);
        libraryDto.setDob(dob);
        libraryDto.setAddress(address);
        libraryDto.setCity(city);
        libraryDto.setPincode(pinCode);
        libraryDto.setMembership(membershipType);
        libraryDto.setOccupation(occupation);
        libraryDto.setInstitution(institution);
        libraryDto.setJoinDate(joiningDate);
        libraryDto.setBooks(booksPerMonth);
        libraryDto.setGenre(favouriteGenre);
        libraryDto.setWebsite(website);
        libraryDto.setUpdates(receiveUpdates);

        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(libraryDto);
        System.out.println("Save Result: " + save);

        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>LibraryMembership</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Library Membership Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

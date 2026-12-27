package com.xworkz.userdata.dao.impl;

import com.xworkz.userdata.dao.UserDao;
import com.xworkz.userdata.dto.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UserDaoImpl implements UserDao {

    private static final String URL = "jdbc:mysql://localhost:3306/user_db";
    private static final String USER = "root";
    private static final String PASSWORD = "1234";

    @Override
    public String saveData(CourseEnrollmentDto courseEnrollmentDto) {
        String insertQuery = "insert into course_enrollment_table(full_name,email,phone_no,course,qualification,graduation_year,start_date,learning_mode,class_time,skill_level,linkedin_url,github_url,hours_per_week,marks,agree_to_terms,topics_to_learn) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, courseEnrollmentDto.getFullName());
                preparedStatement.setString(2, courseEnrollmentDto.getEmail());
                preparedStatement.setLong(3, courseEnrollmentDto.getPhoneNo());
                preparedStatement.setString(4, courseEnrollmentDto.getCourse());
                preparedStatement.setString(5, courseEnrollmentDto.getQualification());
                preparedStatement.setInt(6, courseEnrollmentDto.getGraduationYear());
                preparedStatement.setDate(7, courseEnrollmentDto.getStartDate());
                preparedStatement.setString(8, courseEnrollmentDto.getLearningMode());
                preparedStatement.setTime(9, courseEnrollmentDto.getClassTime());
                preparedStatement.setString(10, courseEnrollmentDto.getSkillLevel());
                preparedStatement.setString(11, courseEnrollmentDto.getLinkedInURL());
                preparedStatement.setString(12, courseEnrollmentDto.getGitHubURL());
                preparedStatement.setInt(13, courseEnrollmentDto.getHoursPerWeek());
                preparedStatement.setString(14, courseEnrollmentDto.getMarks());
                preparedStatement.setBoolean(15, courseEnrollmentDto.isAgreeToTerms());
                preparedStatement.setString(16, courseEnrollmentDto.getTopicsToLearn());

                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return "Course Enrollment Data Saved Successfully..!";
    }

    @Override
    public String saveData(EventRegistrationDto eventRegistrationDto) {
        String insertQuery = "insert into event_registration_table(name,email,mobile,event_date,tickets,ticket_type,organization,designation,city,meal,arrival_time,tshirt_size,website,newsletter,comments) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, eventRegistrationDto.getName());
                preparedStatement.setString(2, eventRegistrationDto.getEmail());
                preparedStatement.setLong(3, eventRegistrationDto.getMobile());
                preparedStatement.setDate(4, eventRegistrationDto.getEventDate());
                preparedStatement.setInt(5, eventRegistrationDto.getTickets());
                preparedStatement.setString(6, eventRegistrationDto.getTicketType());
                preparedStatement.setString(7, eventRegistrationDto.getOrganization());
                preparedStatement.setString(8, eventRegistrationDto.getDesignation());
                preparedStatement.setString(9, eventRegistrationDto.getCity());
                preparedStatement.setString(10, eventRegistrationDto.getMeal());
                preparedStatement.setTime(11, eventRegistrationDto.getArrivalTime());
                preparedStatement.setString(12, eventRegistrationDto.getTshirtSize());
                preparedStatement.setString(13, eventRegistrationDto.getWebsite());
                preparedStatement.setBoolean(14, eventRegistrationDto.isNewsletter());
                preparedStatement.setString(15, eventRegistrationDto.getComments());

                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return "Event Registration Data Saved Successfully..!";
    }

    @Override
    public String saveData(FeedbackSurveyDto feedbackSurveyDto) {
        String insertQuery = "insert into feedback_survey_table(name,email,mobile,visit_date,rating,recommend,ease,feature,contact_time,website,category,resolved,order_id,color,comments) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, feedbackSurveyDto.getName());
                preparedStatement.setString(2, feedbackSurveyDto.getEmail());
                preparedStatement.setLong(3, feedbackSurveyDto.getMobile());
                preparedStatement.setDate(4, feedbackSurveyDto.getVisitDate());
                preparedStatement.setInt(5, feedbackSurveyDto.getRating());
                preparedStatement.setString(6, feedbackSurveyDto.getRecommend());
                preparedStatement.setString(7, feedbackSurveyDto.getEase());
                preparedStatement.setString(8, feedbackSurveyDto.getFeature());
                preparedStatement.setTime(9, feedbackSurveyDto.getContactTime());
                preparedStatement.setString(10, feedbackSurveyDto.getWebsite());
                preparedStatement.setString(11, feedbackSurveyDto.getCategory());
                preparedStatement.setBoolean(12, feedbackSurveyDto.isResolved());
                preparedStatement.setString(13, feedbackSurveyDto.getOrderId());
                preparedStatement.setString(14, feedbackSurveyDto.getColor());
                preparedStatement.setString(15, feedbackSurveyDto.getComments());

                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return "Feedback Survey Data Saved Successfully..!";
    }

    @Override
    public String saveData(HotelBookingDto hotelBookingDto) {
        String insertQuery = "insert into hotel_booking_table(guest_name,email,mobile,check_in,check_out,arrival_time,guests,rooms,room_type,bed_type,floor,budget,id_proof,room_color,requests,file_name) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, hotelBookingDto.getGuestName());
                preparedStatement.setString(2, hotelBookingDto.getEmail());
                preparedStatement.setLong(3, hotelBookingDto.getMobile());
                preparedStatement.setDate(4, hotelBookingDto.getCheckIn());
                preparedStatement.setDate(5, hotelBookingDto.getCheckOut());
                preparedStatement.setTime(6, hotelBookingDto.getArrivalTime());
                preparedStatement.setInt(7, hotelBookingDto.getGuests());
                preparedStatement.setInt(8, hotelBookingDto.getRooms());
                preparedStatement.setString(9, hotelBookingDto.getRoomType());
                preparedStatement.setString(10, hotelBookingDto.getBedType());
                preparedStatement.setInt(11, hotelBookingDto.getFloor());
                preparedStatement.setDouble(12, hotelBookingDto.getBudget());
                preparedStatement.setString(13, hotelBookingDto.getIdProof());
                preparedStatement.setString(14, hotelBookingDto.getRoomColor());
                preparedStatement.setString(15, hotelBookingDto.getRequests());
                preparedStatement.setString(16, hotelBookingDto.getFileName());

                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }

        return "Hotel Booking Data Saved Successfully..!";
    }

    @Override
    public String saveData(JobApplicationDto jobApplicationDto) {
        String insertQuery = "insert into job_application_table(first_name,last_name,email,mobile,dob,gender,qualification,graduation_year,position,experience,expected_salary,available_date,portfolio,cover_letter,resume_file_name) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {

                preparedStatement.setString(1, jobApplicationDto.getFirstName());
                preparedStatement.setString(2, jobApplicationDto.getLastName());
                preparedStatement.setString(3, jobApplicationDto.getEmail());
                preparedStatement.setLong(4, jobApplicationDto.getMobile());
                preparedStatement.setDate(5, jobApplicationDto.getDob());
                preparedStatement.setString(6, jobApplicationDto.getGender());
                preparedStatement.setString(7, jobApplicationDto.getQualification());
                preparedStatement.setInt(8, jobApplicationDto.getGraduationYear());
                preparedStatement.setString(9, jobApplicationDto.getPosition());
                preparedStatement.setString(10, jobApplicationDto.getExperience());
                preparedStatement.setDouble(11, jobApplicationDto.getExpectedSalary());
                preparedStatement.setDate(12, jobApplicationDto.getAvailableDate());
                preparedStatement.setString(13, jobApplicationDto.getPortfolio());
                preparedStatement.setString(14, jobApplicationDto.getCoverLetter());
                preparedStatement.setString(15, jobApplicationDto.getResumeFileName());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "Job Application Data Saved Successfully..!";
    }
    @Override
    public String saveData(LibraryMembershipDto libraryMembershipDto) {
        String insertQuery = "insert into library_membership_table(name,email,mobile,dob,address,city,pincode,membership,occupation,institution,join_date,books,genre,website,updates) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, libraryMembershipDto.getName());
                preparedStatement.setString(2, libraryMembershipDto.getEmail());
                preparedStatement.setLong(3, libraryMembershipDto.getMobile());
                preparedStatement.setDate(4, libraryMembershipDto.getDob());
                preparedStatement.setString(5, libraryMembershipDto.getAddress());
                preparedStatement.setString(6, libraryMembershipDto.getCity());
                preparedStatement.setInt(7, libraryMembershipDto.getPincode());
                preparedStatement.setString(8, libraryMembershipDto.getMembership());
                preparedStatement.setString(9, libraryMembershipDto.getOccupation());
                preparedStatement.setString(10, libraryMembershipDto.getInstitution());
                preparedStatement.setDate(11, libraryMembershipDto.getJoinDate());
                preparedStatement.setInt(12, libraryMembershipDto.getBooks());
                preparedStatement.setString(13, libraryMembershipDto.getGenre());
                preparedStatement.setString(14, libraryMembershipDto.getWebsite());
                preparedStatement.setBoolean(15, libraryMembershipDto.isUpdates());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "Library Membership Data Saved Successfully..!";
    }
    @Override
    public String saveData(ProductOrderDto productOrderDto) {
        String insertQuery = "insert into product_order_table(customer_name,email,mobile,product_name,quantity,size,color,delivery_date,delivery_time,address,pincode,payment_mode,coupon,gift_wrap,rating) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, productOrderDto.getCustomerName());
                preparedStatement.setString(2, productOrderDto.getEmail());
                preparedStatement.setLong(3, productOrderDto.getMobile());
                preparedStatement.setString(4, productOrderDto.getProductName());
                preparedStatement.setInt(5, productOrderDto.getQuantity());
                preparedStatement.setString(6, productOrderDto.getSize());
                preparedStatement.setString(7, productOrderDto.getColor());
                preparedStatement.setDate(8, productOrderDto.getDeliveryDate());
                preparedStatement.setTime(9, productOrderDto.getDeliveryTime());
                preparedStatement.setString(10, productOrderDto.getAddress());
                preparedStatement.setInt(11, productOrderDto.getPincode());
                preparedStatement.setString(12, productOrderDto.getPaymentMode());
                preparedStatement.setString(13, productOrderDto.getCoupon());
                preparedStatement.setBoolean(14, productOrderDto.isGiftWrap());
                preparedStatement.setInt(15, productOrderDto.getRating());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "Product Order Data Saved Successfully..!";
    }
    @Override
    public String saveData(TravelBookingDto travelBookingDto) {
        String insertQuery = "insert into travel_booking_table(traveller_name,email,mobile,from_city,destination,departure_date,return_date,travellers,class_type,transport,departure_time,budget,passport,meal,requests) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, travelBookingDto.getTravellerName());
                preparedStatement.setString(2, travelBookingDto.getEmail());
                preparedStatement.setLong(3, travelBookingDto.getMobile());
                preparedStatement.setString(4, travelBookingDto.getFromCity());
                preparedStatement.setString(5, travelBookingDto.getDestination());
                preparedStatement.setDate(6, travelBookingDto.getDepartureDate());
                preparedStatement.setDate(7, travelBookingDto.getReturnDate());
                preparedStatement.setInt(8, travelBookingDto.getTravellers());
                preparedStatement.setString(9, travelBookingDto.getClassType());
                preparedStatement.setString(10, travelBookingDto.getTransport());
                preparedStatement.setTime(11, travelBookingDto.getDepartureTime());
                preparedStatement.setDouble(12, travelBookingDto.getBudget());
                preparedStatement.setString(13, travelBookingDto.getPassport());
                preparedStatement.setString(14, travelBookingDto.getMeal());
                preparedStatement.setString(15, travelBookingDto.getRequests());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "Travel Booking Data Saved Successfully..!";
    }
    @Override
    public String saveData(UserProfileDto userProfileDto) {
        String insertQuery = "insert into user_profile_table(first_name,last_name,email,mobile,alt_mobile,age,gender,dob,nationality,blood_group,marital_status,occupation,income,website,comment,file_name) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, userProfileDto.getFirstName());
                preparedStatement.setString(2, userProfileDto.getLastName());
                preparedStatement.setString(3, userProfileDto.getEmail());
                preparedStatement.setLong(4, userProfileDto.getMobile());
                preparedStatement.setLong(5, userProfileDto.getAltMobile());
                preparedStatement.setInt(6, userProfileDto.getAge());
                preparedStatement.setString(7, userProfileDto.getGender());
                preparedStatement.setDate(8, userProfileDto.getDob());
                preparedStatement.setString(9, userProfileDto.getNationality());
                preparedStatement.setString(10, userProfileDto.getBloodGroup());
                preparedStatement.setString(11, userProfileDto.getMaritalStatus());
                preparedStatement.setString(12, userProfileDto.getOccupation());
                preparedStatement.setDouble(13, userProfileDto.getIncome());
                preparedStatement.setString(14, userProfileDto.getWebsite());
                preparedStatement.setString(15, userProfileDto.getComment());
                preparedStatement.setString(16, userProfileDto.getFileName());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "User Profile Data Saved Successfully..!";
    }
    @Override
    public String saveData(VehicleRegistrationDto vehicleRegistrationDto) {
        String insertQuery = "insert into vehicle_registration_table(owner_name,email,mobile,vehicle_number,make,model,vehicle_type,fuel_type,year,purchase_date,engine_number,chassis_number,insurance_expiry,notes,file_name) values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);
                 PreparedStatement preparedStatement = connection.prepareStatement(insertQuery)) {
                preparedStatement.setString(1, vehicleRegistrationDto.getOwnerName());
                preparedStatement.setString(2, vehicleRegistrationDto.getEmail());
                preparedStatement.setLong(3, vehicleRegistrationDto.getMobile());
                preparedStatement.setString(4, vehicleRegistrationDto.getVehicleNumber());
                preparedStatement.setString(5, vehicleRegistrationDto.getMake());
                preparedStatement.setString(6, vehicleRegistrationDto.getModel());
                preparedStatement.setString(7, vehicleRegistrationDto.getVehicleType());
                preparedStatement.setString(8, vehicleRegistrationDto.getFuelType());
                preparedStatement.setInt(9, vehicleRegistrationDto.getYear());
                preparedStatement.setDate(10, vehicleRegistrationDto.getPurchaseDate());
                preparedStatement.setString(11, vehicleRegistrationDto.getEngineNumber());
                preparedStatement.setString(12, vehicleRegistrationDto.getChassisNumber());
                preparedStatement.setDate(13, vehicleRegistrationDto.getInsuranceExpiry());
                preparedStatement.setString(14, vehicleRegistrationDto.getNotes());
                preparedStatement.setString(15, vehicleRegistrationDto.getFileName());
                preparedStatement.executeUpdate();
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new RuntimeException(e);
        }
        return "Vehicle Registration Data Saved Successfully..!";
    }
}
package com.xworkz.userdata.service.impl;

import com.xworkz.userdata.dao.UserDao;
import com.xworkz.userdata.dao.impl.UserDaoImpl;
import com.xworkz.userdata.dto.*;
import com.xworkz.userdata.service.UserService;

public class UserServiceImpl implements UserService {

    private final UserDao userDao = new UserDaoImpl();

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    private boolean isValidEmail(String email) {
        return !isBlank(email) && email.contains("@") && email.contains(".");
    }

    private boolean isValidMobile(long mobile) {
        return mobile >= 6000000000L && mobile <= 9999999999L;
    }

    @Override
    public String validateAndSave(CourseEnrollmentDto dto) {
        if (dto == null) {
            return "Invalid Course Enrollment data.";
        }
        if (isBlank(dto.getFullName()) || dto.getFullName().trim().length() < 3) {
            return "Full name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getPhoneNo())) {
            return "Please enter a valid 10-digit phone number.";
        }
        if (isBlank(dto.getCourse())) {
            return "Please select a course.";
        }
        if (dto.getGraduationYear() <= 0) {
            return "Please select your graduation year.";
        }
        if (dto.getHoursPerWeek() <= 0) {
            return "Hours per week must be greater than 0.";
        }
        if (!dto.isAgreeToTerms()) {
            return "Please agree to the terms and conditions.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(EventRegistrationDto dto) {
        if (dto == null) {
            return "Invalid Event Registration data.";
        }
        if (dto.getName()==null||dto.getName().isEmpty()) {
            return "Full name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (dto.getEventDate() == null) {
            return "Event date is required.";
        }
        if (dto.getTickets() <= 0) {
            return "Number of tickets must be at least 1.";
        }
        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(FeedbackSurveyDto dto) {
        if (dto == null) {
            return "Invalid Feedback Survey data.";
        }
        if (isBlank(dto.getName()) || dto.getName().trim().length() < 3) {
            return "Name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (dto.getRating() < 1 || dto.getRating() > 5) {
            return "Rating must be between 1 and 5.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(HotelBookingDto dto) {
        if (dto == null) {
            return "Invalid Hotel Booking data.";
        }
        if (isBlank(dto.getGuestName()) || dto.getGuestName().trim().length() < 3) {
            return "Guest name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (dto.getCheckIn() == null || dto.getCheckOut() == null) {
            return "Check-in and check-out dates are required.";
        }
        if (!dto.getCheckOut().after(dto.getCheckIn())) {
            return "Check-out date must be after check-in date.";
        }
        if (dto.getGuests() <= 0 || dto.getRooms() <= 0) {
            return "Guests and rooms must be at least 1.";
        }
        if (dto.getBudget() <= 0) {
            return "Budget per night must be greater than 0.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(JobApplicationDto dto) {
        if (dto == null) {
            return "Invalid Job Application data.";
        }
        if (isBlank(dto.getFirstName()) || isBlank(dto.getLastName())) {
            return "First name and last name are required.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (isBlank(dto.getPosition())) {
            return "Applying position is required.";
        }
        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(LibraryMembershipDto dto) {
        if (dto == null) {
            return "Invalid Library Membership data.";
        }
        if (isBlank(dto.getName()) || dto.getName().trim().length() < 3) {
            return "Full name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (dto.getPincode() < 100000 || dto.getPincode() > 999999) {
            return "Please enter a valid 6-digit PIN code.";
        }
        if (dto.getBooks() <= 0) {
            return "Books per month must be at least 1.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(ProductOrderDto dto) {
        if (dto == null) {
            return "Invalid Product Order data.";
        }
        if (isBlank(dto.getCustomerName()) || dto.getCustomerName().trim().length() < 3) {
            return "Customer name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (isBlank(dto.getProductName())) {
            return "Product name is required.";
        }
        if (dto.getQuantity() <= 0) {
            return "Quantity must be at least 1.";
        }
        if (dto.getPincode() < 100000 || dto.getPincode() > 999999) {
            return "Please enter a valid 6-digit PIN code.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(TravelBookingDto dto) {
        if (dto == null) {
            return "Invalid Travel Booking data.";
        }
        if (isBlank(dto.getTravellerName()) || dto.getTravellerName().trim().length() < 3) {
            return "Traveller name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (isBlank(dto.getFromCity()) || isBlank(dto.getDestination())) {
            return "From city and destination are required.";
        }
        if (dto.getDepartureDate() == null) {
            return "Departure date is required.";
        }
        if (dto.getReturnDate() != null && dto.getReturnDate().before(dto.getDepartureDate())) {
            return "Return date cannot be before departure date.";
        }
        if (dto.getTravellers() <= 0 || dto.getBudget() <= 0) {
            return "Travellers and budget must be greater than 0.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(UserProfileDto dto) {
        if (dto == null) {
            return "Invalid User Profile data.";
        }
        if (isBlank(dto.getFirstName()) || isBlank(dto.getLastName())) {
            return "First name and last name are required.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (dto.getAge() <= 0 || dto.getAge() > 120) {
            return "Please enter a valid age.";
        }
        if (dto.getIncome() < 0) {
            return "Annual income cannot be negative.";
        }

        return userDao.saveData(dto);
    }

    @Override
    public String validateAndSave(VehicleRegistrationDto dto) {
        if (dto == null) {
            return "Invalid Vehicle Registration data.";
        }
        if (isBlank(dto.getOwnerName()) || dto.getOwnerName().trim().length() < 3) {
            return "Owner name must be at least 3 characters.";
        }
        if (!isValidEmail(dto.getEmail())) {
            return "Please enter a valid email address.";
        }
        if (!isValidMobile(dto.getMobile())) {
            return "Please enter a valid 10-digit mobile number.";
        }
        if (isBlank(dto.getVehicleNumber()) || isBlank(dto.getMake()) || isBlank(dto.getModel())) {
            return "Vehicle number, make, and model are required.";
        }
        if (dto.getYear() < 1950 || dto.getYear() > 2027) {
            return "Please enter a valid manufacturing year.";
        }

        return userDao.saveData(dto);
    }
}

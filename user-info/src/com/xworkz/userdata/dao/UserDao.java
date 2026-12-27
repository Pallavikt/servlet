package com.xworkz.userdata.dao;

import com.xworkz.userdata.dto.*;

public interface UserDao {

    String saveData(CourseEnrollmentDto courseEnrollmentDto);

    String saveData(EventRegistrationDto eventRegistrationDto);

    String saveData(FeedbackSurveyDto feedbackSurveyDto);

    String saveData(HotelBookingDto hotelBookingDto);

    String saveData(JobApplicationDto jobApplicationDto);

    String saveData(LibraryMembershipDto libraryMembershipDto);

    String saveData(ProductOrderDto productOrderDto);

    String saveData(TravelBookingDto travelBookingDto);

    String saveData(UserProfileDto userProfileDto);

    String saveData(VehicleRegistrationDto vehicleRegistrationDto);
}

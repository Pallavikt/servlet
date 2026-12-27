package com.xworkz.userdata.service;

import com.xworkz.userdata.dto.*;

public interface UserService {

    String validateAndSave(CourseEnrollmentDto courseEnrollmentDto);

    String validateAndSave(EventRegistrationDto eventRegistrationDto);

    String validateAndSave(FeedbackSurveyDto feedbackSurveyDto);

    String validateAndSave(HotelBookingDto hotelBookingDto);

    String validateAndSave(JobApplicationDto jobApplicationDto);

    String validateAndSave(LibraryMembershipDto libraryMembershipDto);

    String validateAndSave(ProductOrderDto productOrderDto);

    String validateAndSave(TravelBookingDto travelBookingDto);

    String validateAndSave(UserProfileDto userProfileDto);

    String validateAndSave(VehicleRegistrationDto vehicleRegistrationDto);
}

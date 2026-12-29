package com.xworkz.cothas;

import com.xworkz.cothas.dto.UfoSightingDto;
import com.xworkz.cothas.service.UfoSightingService;
import com.xworkz.cothas.service.impl.UfoSightingServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Time;

@WebServlet(loadOnStartup = 1, urlPatterns = "/ufo")
public class UfoSightingServlet extends GenericServlet {

    UfoSightingDto ufoSightingDto = new UfoSightingDto();
    UfoSightingService ufoSightingService = new UfoSightingServiceImpl();

    public UfoSightingServlet() {
        System.out.println("UfoSightingServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("UfoSightingServlet inside service method");

        String witnessAlias = servletRequest.getParameter("witnessAlias");
        String coordinatesOrCity = servletRequest.getParameter("coordinatesOrCity");
        String craftShape = servletRequest.getParameter("craftShape");

        Time sightingTime = Time.valueOf(servletRequest.getParameter("sightingTime") + ":00");

        boolean abductionAttempted = servletRequest.getParameter("abductionAttempted") != null;

        ufoSightingDto.setWitnessAlias(witnessAlias);
        ufoSightingDto.setCoordinatesOrCity(coordinatesOrCity);
        ufoSightingDto.setCraftShape(craftShape);
        ufoSightingDto.setSightingTime(sightingTime);
        ufoSightingDto.setAbductionAttempted(abductionAttempted);

        boolean saved = ufoSightingService.saveUfoSighting(ufoSightingDto);

        servletResponse.setContentType("text/html");

        servletResponse.getWriter().println(
                "<html>" +
                        "<head>" +
                        "<title>UFO Sighting Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +

                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        (saved ?
                                "<div class='alert alert-success text-center shadow'>" +
                                        "<h4>UFO Sighting Registered Successfully!</h4>" +
                                        "<p>Your sighting details have been saved.</p>" +
                                        "</div>" :

                                "<div class='alert alert-danger text-center shadow'>" +
                                        "<h4>Failed to Register UFO Sighting!</h4>" +
                                        "<p>Please try again.</p>" +
                                        "</div>") +

                        "<div class='text-center'>" +
                        "<a href='ufo-sighting.html' class='btn btn-dark'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}
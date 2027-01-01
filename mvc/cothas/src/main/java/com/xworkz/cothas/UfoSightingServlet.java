package com.xworkz.cothas;

import com.xworkz.cothas.dto.UfoSightingDto;
import com.xworkz.cothas.service.UfoSightingService;
import com.xworkz.cothas.service.impl.UfoSightingServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Time;

@WebServlet(loadOnStartup = 1, urlPatterns = "/ufo")
public class UfoSightingServlet extends HttpServlet {

    UfoSightingDto ufoSightingDto = new UfoSightingDto();
    UfoSightingService ufoSightingService = new UfoSightingServiceImpl();

    public UfoSightingServlet() {
        System.out.println("UfoSightingServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("UfoSightingServlet inside service method");

        String witnessAlias = req.getParameter("witnessAlias");
        String coordinatesOrCity = req.getParameter("coordinatesOrCity");
        String craftShape = req.getParameter("craftShape");

        Time sightingTime = Time.valueOf(req.getParameter("sightingTime") + ":00");

        boolean abductionAttempted = req.getParameter("abductionAttempted") != null;

        ufoSightingDto.setWitnessAlias(witnessAlias);
        ufoSightingDto.setCoordinatesOrCity(coordinatesOrCity);
        ufoSightingDto.setCraftShape(craftShape);
        ufoSightingDto.setSightingTime(sightingTime);
        ufoSightingDto.setAbductionAttempted(abductionAttempted);

        boolean saved = ufoSightingService.saveUfoSighting(ufoSightingDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("ufo-sighting.jsp");

        requestDispatcher.forward(req, resp);
    }
}
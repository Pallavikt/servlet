package com.xworkz.cothas;

import com.xworkz.cothas.dto.GhostLogDto;
import com.xworkz.cothas.service.GhostLogService;
import com.xworkz.cothas.service.impl.GhostLogServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/ghost")
public class GhostLogServlet extends HttpServlet {

    GhostLogDto ghostLogDto = new GhostLogDto();
    GhostLogService ghostLogService = new GhostLogServiceImpl();

    public GhostLogServlet() {
        System.out.println("GhostLogServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("GhostLogServlet inside service method");

        String locationName = req.getParameter("locationName");
        double emfReading = Double.parseDouble(req.getParameter("emfReading"));
        String coldSpotDetected = req.getParameter("coldSpotDetected");

        String[] activityTypes = req.getParameterValues("activityTypes");

        String activities = activityTypes != null
                ? String.join(", ", activityTypes)
                : "";

        ghostLogDto.setLocationName(locationName);
        ghostLogDto.setEmfReading(emfReading);
        ghostLogDto.setColdSpotDetected(coldSpotDetected);
        ghostLogDto.setActivityTypes(activities);

        boolean saved = ghostLogService.saveGhostLog(ghostLogDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("ghost-log.jsp");

        requestDispatcher.forward(req, resp);
    }
}
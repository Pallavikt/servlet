package com.xworkz.cothas;

import com.xworkz.cothas.dto.GhostLogDto;
import com.xworkz.cothas.service.GhostLogService;
import com.xworkz.cothas.service.impl.GhostLogServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/ghost")
public class GhostLogServlet extends GenericServlet {

    GhostLogDto ghostLogDto = new GhostLogDto();
    GhostLogService ghostLogService = new GhostLogServiceImpl();

    public GhostLogServlet() {
        System.out.println("GhostLogServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("GhostLogServlet inside service method");

        String locationName = servletRequest.getParameter("locationName");

        double emfReading = Double.parseDouble(servletRequest.getParameter("emfReading"));

        String coldSpotDetected = servletRequest.getParameter("coldSpotDetected");

        String[] activityTypes = servletRequest.getParameterValues("activityTypes");

        String activities = activityTypes != null ? String.join(", ", activityTypes) : "";

        ghostLogDto.setLocationName(locationName);
        ghostLogDto.setEmfReading(emfReading);
        ghostLogDto.setColdSpotDetected(coldSpotDetected);
        ghostLogDto.setActivityTypes(activities);

        boolean saved = ghostLogService.saveGhostLog(ghostLogDto);

        servletResponse.setContentType("text/html");

        servletResponse.getWriter().println(
                "<html>" +
                        "<head>" +
                        "<title>Ghost Log Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +

                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        (saved ?
                                "<div class='alert alert-success text-center shadow'>" +
                                        "<h4>Investigation Log Saved Successfully!</h4>" +
                                        "<p>Your paranormal investigation details have been recorded.</p>" +
                                        "</div>" :

                                "<div class='alert alert-danger text-center shadow'>" +
                                        "<h4>Failed to Save Investigation Log!</h4>" +
                                        "<p>Please try again.</p>" +
                                        "</div>") +

                        "<div class='text-center'>" +
                        "<a href='ghost-log.html' class='btn btn-dark'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}
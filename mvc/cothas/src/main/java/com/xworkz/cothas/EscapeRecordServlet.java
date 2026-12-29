package com.xworkz.cothas;

import com.xworkz.cothas.dto.EscapeRecordDto;
import com.xworkz.cothas.service.EscapeRecordService;
import com.xworkz.cothas.service.impl.EscapeRecordServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/escape")
public class EscapeRecordServlet extends GenericServlet {

    private EscapeRecordService escapeRecordService = new EscapeRecordServiceImpl();

    public EscapeRecordServlet() {
        System.out.println("EscapeRecordServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Escape Room Servlet Started");

        String teamName = servletRequest.getParameter("teamName");
        String roomTheme = servletRequest.getParameter("roomTheme");
        int completionMinutes = Integer.parseInt(servletRequest.getParameter("completionMinutes"));
        int hintsUsed = Integer.parseInt(servletRequest.getParameter("hintsUsed"));
        boolean escapedInTime = servletRequest.getParameter("escapedInTime") != null;

        int finalScore = 1000 - (hintsUsed * 50);

        EscapeRecordDto escapeRecordDto = new EscapeRecordDto();

        escapeRecordDto.setTeamName(teamName);
        escapeRecordDto.setRoomTheme(roomTheme);
        escapeRecordDto.setCompletionMinutes(completionMinutes);
        escapeRecordDto.setHintsUsed(hintsUsed);
        escapeRecordDto.setEscapedInTime(escapedInTime);
        escapeRecordDto.setFinalScore(finalScore);

        boolean saved = escapeRecordService.saveRecord(escapeRecordDto);

        servletResponse.setContentType("text/html");

        if (saved) {
            servletResponse.getWriter().println(
                    "<html><head><title>Success</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-success'>Record saved successfully! Final Score: " + finalScore + "</div>" +
                            "<a href='escape-room.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        } else {
            servletResponse.getWriter().println(
                    "<html><head><title>Failed</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Failed to save record!</div>" +
                            "<a href='escape-room.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        }
    }
}
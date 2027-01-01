package com.xworkz.cothas;

import com.xworkz.cothas.dto.EscapeRecordDto;
import com.xworkz.cothas.service.EscapeRecordService;
import com.xworkz.cothas.service.impl.EscapeRecordServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/escape")
public class EscapeRecordServlet extends HttpServlet {

    EscapeRecordDto escapeRecordDto = new EscapeRecordDto();
    EscapeRecordService escapeRecordService = new EscapeRecordServiceImpl();

    public EscapeRecordServlet() {
        System.out.println("EscapeRecordServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("EscapeRecordServlet inside service method");

        String teamName = req.getParameter("teamName");
        String roomTheme = req.getParameter("roomTheme");
        int completionMinutes = Integer.parseInt(req.getParameter("completionMinutes"));
        int hintsUsed = Integer.parseInt(req.getParameter("hintsUsed"));

        boolean escapedInTime = req.getParameter("escapedInTime") != null;

        int finalScore = 1000 - (hintsUsed * 50);

        escapeRecordDto.setTeamName(teamName);
        escapeRecordDto.setRoomTheme(roomTheme);
        escapeRecordDto.setCompletionMinutes(completionMinutes);
        escapeRecordDto.setHintsUsed(hintsUsed);
        escapeRecordDto.setEscapedInTime(escapedInTime);
        escapeRecordDto.setFinalScore(finalScore);

        boolean saved = escapeRecordService.saveRecord(escapeRecordDto);

        req.setAttribute("saved", saved);
        req.setAttribute("finalScore", finalScore);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("escape-room.jsp");
        requestDispatcher.forward(req, resp);
    }
}
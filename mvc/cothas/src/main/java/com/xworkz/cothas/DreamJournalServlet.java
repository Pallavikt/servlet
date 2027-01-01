package com.xworkz.cothas;

import com.xworkz.cothas.dto.DreamJournalDto;
import com.xworkz.cothas.service.DreamJournalService;
import com.xworkz.cothas.service.impl.DreamJournalServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet(loadOnStartup = 1, urlPatterns = "/dream")
public class DreamJournalServlet extends HttpServlet {

    DreamJournalDto dreamJournalDto = new DreamJournalDto();
    DreamJournalService dreamJournalService = new DreamJournalServiceImpl();

    public DreamJournalServlet() {
        System.out.println("DreamJournalServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("DreamJournalServlet inside service method");

        String dreamerName = req.getParameter("dreamerName");
        String dreamDateValue = req.getParameter("dreamDate");
        int lucidityLevel = Integer.parseInt(req.getParameter("lucidityLevel"));
        boolean recurringDream = req.getParameter("recurringDream") != null;
        String dreamPlot = req.getParameter("dreamPlot");

        Date dreamDate = Date.valueOf(dreamDateValue);

        if (dreamerName == null || dreamerName.trim().isEmpty()) {
            dreamerName = "Anonymous";
        }

        dreamJournalDto.setDreamerName(dreamerName);
        dreamJournalDto.setDreamDate(dreamDate);
        dreamJournalDto.setLucidityLevel(lucidityLevel);
        dreamJournalDto.setRecurringDream(recurringDream);
        dreamJournalDto.setDreamPlot(dreamPlot);

        boolean saved = dreamJournalService.saveDream(dreamJournalDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("dream-journal.jsp");

        requestDispatcher.forward(req, resp);
    }
}
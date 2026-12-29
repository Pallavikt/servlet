package com.xworkz.cothas;

import com.xworkz.cothas.dto.DreamJournalDto;
import com.xworkz.cothas.service.DreamJournalService;
import com.xworkz.cothas.service.impl.DreamJournalServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;

@WebServlet(loadOnStartup = 1, urlPatterns = "/dream")
public class DreamJournalServlet extends GenericServlet {

    private DreamJournalService dreamJournalService = new DreamJournalServiceImpl();

    public DreamJournalServlet() {
        System.out.println("DreamJournalServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Dream Journal Servlet Started");

        String dreamerName = servletRequest.getParameter("dreamerName");
        Date dreamDate = Date.valueOf(servletRequest.getParameter("dreamDate"));
        int lucidityLevel = Integer.parseInt(servletRequest.getParameter("lucidityLevel"));
        boolean recurringDream = servletRequest.getParameter("recurringDream") != null;
        String dreamPlot = servletRequest.getParameter("dreamPlot");

        if (dreamerName == null || dreamerName.trim().isEmpty()) {
            dreamerName = "Anonymous";
        }

        DreamJournalDto dreamJournalDto = new DreamJournalDto();

        dreamJournalDto.setDreamerName(dreamerName);
        dreamJournalDto.setDreamDate(dreamDate);
        dreamJournalDto.setLucidityLevel(lucidityLevel);
        dreamJournalDto.setRecurringDream(recurringDream);
        dreamJournalDto.setDreamPlot(dreamPlot);

        boolean saved = dreamJournalService.saveDream(dreamJournalDto);

        servletResponse.setContentType("text/html");

        if (saved) {
            servletResponse.getWriter().println(
                    "<html><head><title>Success</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-success'>Dream saved successfully!</div>" +
                            "<a href='dream-journal.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        } else {
            servletResponse.getWriter().println(
                    "<html><head><title>Failed</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Failed to save dream!</div>" +
                            "<a href='dream-journal.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        }
    }
}
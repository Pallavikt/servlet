package com.xworkz.cothas;

import com.xworkz.cothas.dto.ArcadeScoreDto;
import com.xworkz.cothas.service.ArcadeScoreService;
import com.xworkz.cothas.service.impl.ArcadeScoreServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/arcade")
public class ArcadeScoreServlet extends HttpServlet {

    ArcadeScoreDto arcadeScoreDto = new ArcadeScoreDto();
    ArcadeScoreService arcadeScoreService = new ArcadeScoreServiceImpl();

    public ArcadeScoreServlet() {
        System.out.println("ArcadeScoreServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("ArcadeScoreServlet inside service method");

        String playerInitials = req.getParameter("playerInitials");
        String arcadeMachine = req.getParameter("arcadeMachine");

        long finalScore = Long.parseLong(req.getParameter("finalScore"));
        int coinsUsed = Integer.parseInt(req.getParameter("coinsUsed"));

        arcadeScoreDto.setPlayerInitials(playerInitials);
        arcadeScoreDto.setArcadeMachine(arcadeMachine);
        arcadeScoreDto.setFinalScore(finalScore);
        arcadeScoreDto.setCoinsUsed(coinsUsed);

        boolean saved = arcadeScoreService.saveArcadeScore(arcadeScoreDto);

        req.setAttribute("saved", saved);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("arcade-score.jsp");
        requestDispatcher.forward(req, resp);
    }
}

       /* servletResponse.setContentType("text/html");

        servletResponse.getWriter().println(
                "<html>" +
                        "<head>" +
                        "<title>Arcade Score Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +

                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        (saved ?
                                "<div class='alert alert-success text-center shadow'>" +
                                        "<h4>High Score Submitted Successfully!</h4>" +
                                        "<p>Your arcade score has been added to the Hall of Fame.</p>" +
                                        "</div>" :

                                "<div class='alert alert-danger text-center shadow'>" +
                                        "<h4>Failed to Submit High Score!</h4>" +
                                        "<p>Please try again.</p>" +
                                        "</div>") +

                        "<div class='text-center'>" +
                        "<a href='arcade-score.jsp' class='btn btn-primary'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );*/
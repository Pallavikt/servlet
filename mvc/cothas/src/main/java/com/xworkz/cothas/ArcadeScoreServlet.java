package com.xworkz.cothas;

import com.xworkz.cothas.dto.ArcadeScoreDto;
import com.xworkz.cothas.service.ArcadeScoreService;
import com.xworkz.cothas.service.impl.ArcadeScoreServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/arcade")
public class ArcadeScoreServlet extends GenericServlet {

    ArcadeScoreDto arcadeScoreDto = new ArcadeScoreDto();
    ArcadeScoreService arcadeScoreService = new ArcadeScoreServiceImpl();

    public ArcadeScoreServlet() {
        System.out.println("ArcadeScoreServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("ArcadeScoreServlet inside service method");

        String playerInitials = servletRequest.getParameter("playerInitials");
        String arcadeMachine = servletRequest.getParameter("arcadeMachine");

        long finalScore = Long.parseLong(servletRequest.getParameter("finalScore"));
        int coinsUsed = Integer.parseInt(servletRequest.getParameter("coinsUsed"));

        arcadeScoreDto.setPlayerInitials(playerInitials);
        arcadeScoreDto.setArcadeMachine(arcadeMachine);
        arcadeScoreDto.setFinalScore(finalScore);
        arcadeScoreDto.setCoinsUsed(coinsUsed);

        boolean saved = arcadeScoreService.saveArcadeScore(arcadeScoreDto);

        servletResponse.setContentType("text/html");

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
                        "<a href='arcade-score.html' class='btn btn-primary'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}
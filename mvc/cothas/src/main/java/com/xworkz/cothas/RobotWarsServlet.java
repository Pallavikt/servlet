package com.xworkz.cothas;

import com.xworkz.cothas.dto.RobotWarsDto;
import com.xworkz.cothas.service.RobotWarsService;
import com.xworkz.cothas.service.impl.RobotWarsServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/robot")
public class RobotWarsServlet extends GenericServlet {

    private RobotWarsService robotWarsService = new RobotWarsServiceImpl();

    public RobotWarsServlet() {
        System.out.println("RobotWarsServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Robot Wars Servlet Started");

        String botName = servletRequest.getParameter("botName");
        String builderTeam = servletRequest.getParameter("builderTeam");
        String weightClass = servletRequest.getParameter("weightClass");
        String primaryWeapon = servletRequest.getParameter("primaryWeapon");
        double entryFeePaid = Double.parseDouble(servletRequest.getParameter("entryFeePaid"));

        servletResponse.setContentType("text/html");

        if (entryFeePaid <= 0) {
            servletResponse.getWriter().println(
                    "<html><head><title>Invalid Fee</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Entry fee must be greater than zero!</div>" +
                            "<a href='robot-wars.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
            return;
        }

        RobotWarsDto robotWarsDto = new RobotWarsDto();

        robotWarsDto.setBotName(botName);
        robotWarsDto.setBuilderTeam(builderTeam);
        robotWarsDto.setWeightClass(weightClass);
        robotWarsDto.setPrimaryWeapon(primaryWeapon);
        robotWarsDto.setEntryFeePaid(entryFeePaid);

        boolean saved = robotWarsService.saveRobot(robotWarsDto);

        if (saved) {
            servletResponse.getWriter().println(
                    "<html><head><title>Success</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-success'>Robot registered successfully!</div>" +
                            "<a href='robot-wars.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        } else {
            servletResponse.getWriter().println(
                    "<html><head><title>Failed</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Robot registration failed!</div>" +
                            "<a href='robot-wars.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        }
    }
}
package com.xworkz.cothas;

import com.xworkz.cothas.dto.RobotWarsDto;
import com.xworkz.cothas.service.RobotWarsService;
import com.xworkz.cothas.service.impl.RobotWarsServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/robot")
public class RobotWarsServlet extends HttpServlet {

    RobotWarsDto robotWarsDto = new RobotWarsDto();
    RobotWarsService robotWarsService = new RobotWarsServiceImpl();

    public RobotWarsServlet() {
        System.out.println("RobotWarsServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("RobotWarsServlet inside service method");

        String botName = req.getParameter("botName");
        String builderTeam = req.getParameter("builderTeam");
        String weightClass = req.getParameter("weightClass");
        String primaryWeapon = req.getParameter("primaryWeapon");

        double entryFeePaid = Double.parseDouble(req.getParameter("entryFeePaid"));

        if (entryFeePaid <= 0) {
            req.setAttribute("error", "Entry fee must be greater than zero.");

            RequestDispatcher requestDispatcher =
                    req.getRequestDispatcher("robot-wars.jsp");

            requestDispatcher.forward(req, resp);
            return;
        }

        robotWarsDto.setBotName(botName);
        robotWarsDto.setBuilderTeam(builderTeam);
        robotWarsDto.setWeightClass(weightClass);
        robotWarsDto.setPrimaryWeapon(primaryWeapon);
        robotWarsDto.setEntryFeePaid(entryFeePaid);

        boolean saved = robotWarsService.saveRobot(robotWarsDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("robot-wars.jsp");

        requestDispatcher.forward(req, resp);
    }
}
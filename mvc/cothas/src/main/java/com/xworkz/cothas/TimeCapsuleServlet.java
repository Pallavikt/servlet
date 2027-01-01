package com.xworkz.cothas;

import com.xworkz.cothas.dto.TimeCapsuleDto;
import com.xworkz.cothas.service.TimeCapsuleService;
import com.xworkz.cothas.service.impl.TimeCapsuleServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;

@WebServlet(loadOnStartup = 1, urlPatterns = "/capsule")
public class TimeCapsuleServlet extends HttpServlet {

    TimeCapsuleDto timeCapsuleDto = new TimeCapsuleDto();
    TimeCapsuleService timeCapsuleService = new TimeCapsuleServiceImpl();

    public TimeCapsuleServlet() {
        System.out.println("TimeCapsuleServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("TimeCapsuleServlet inside service method");

        String senderName = req.getParameter("senderName");
        String recipientEmail = req.getParameter("recipientEmail");
        String secretMessage = req.getParameter("secretMessage");
        Date unlockDate = Date.valueOf(req.getParameter("unlockDate"));

        timeCapsuleDto.setSenderName(senderName);
        timeCapsuleDto.setRecipientEmail(recipientEmail);
        timeCapsuleDto.setSecretMessage(secretMessage);
        timeCapsuleDto.setUnlockDate(unlockDate);

        boolean saved = timeCapsuleService.saveTimeCapsule(timeCapsuleDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("time-capsule.jsp");

        requestDispatcher.forward(req, resp);
    }
}
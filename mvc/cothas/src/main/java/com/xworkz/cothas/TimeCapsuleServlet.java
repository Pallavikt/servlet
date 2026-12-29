package com.xworkz.cothas;

import com.xworkz.cothas.dto.TimeCapsuleDto;
import com.xworkz.cothas.service.TimeCapsuleService;
import com.xworkz.cothas.service.impl.TimeCapsuleServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;

@WebServlet(loadOnStartup = 1, urlPatterns = "/capsule")
public class TimeCapsuleServlet extends GenericServlet {
    TimeCapsuleDto timeCapsuleDto = new TimeCapsuleDto();
    TimeCapsuleService timeCapsuleService = new TimeCapsuleServiceImpl();

    public TimeCapsuleServlet(){
        System.out.println("TimeCapsuleServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("TimeCapsuleServlet inside service method");

        String senderName = servletRequest.getParameter("senderName");
        String recipientEmail = servletRequest.getParameter("recipientEmail");
        String secretMessage = servletRequest.getParameter("secretMessage");
        Date unlockDate = Date.valueOf(servletRequest.getParameter("unlockDate"));

        timeCapsuleDto.setSenderName(senderName);
        timeCapsuleDto.setRecipientEmail(recipientEmail);
        timeCapsuleDto.setSecretMessage(secretMessage);
        timeCapsuleDto.setUnlockDate(unlockDate);

        boolean saved = timeCapsuleService.saveTimeCapsule(timeCapsuleDto);

        servletResponse.setContentType("text/html");

        servletResponse.getWriter().println(
                "<html>" +
                        "<head>" +
                        "<title>Time Capsule Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +

                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        (saved ?
                                "<div class='alert alert-success text-center shadow'>" +
                                        "<h4>Time Capsule Saved Successfully!</h4>" +
                                        "<p>Your secret message has been stored in the database.</p>" +
                                        "</div>" :

                                "<div class='alert alert-danger text-center shadow'>" +
                                        "<h4>Failed to Save Time Capsule!</h4>" +
                                        "<p>Please try again.</p>" +
                                        "</div>") +

                        "<div class='text-center'>" +
                        "<a href='time-capsule.html' class='btn btn-primary'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }

}

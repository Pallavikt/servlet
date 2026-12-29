package com.xworkz.cothas;

import com.xworkz.cothas.dto.CyberOrderDto;
import com.xworkz.cothas.service.CyberOrderService;
import com.xworkz.cothas.service.impl.CyberOrderServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/cyberware")
public class CyberOrderServlet extends GenericServlet {

    CyberOrderDto cyberOrderDto = new CyberOrderDto();
    CyberOrderService cyberOrderService = new CyberOrderServiceImpl();

    public CyberOrderServlet() {
        System.out.println("CyberOrderServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("CyberOrderServlet inside service method");

        String runnerHandle = servletRequest.getParameter("runnerHandle");
        String implantName = servletRequest.getParameter("implantName");

        int humanityCost = Integer.parseInt(servletRequest.getParameter("humanityCost"));
        double cryptoCredits = Double.parseDouble(servletRequest.getParameter("cryptoCredits"));

        cyberOrderDto.setRunnerHandle(runnerHandle);
        cyberOrderDto.setImplantName(implantName);
        cyberOrderDto.setHumanityCost(humanityCost);
        cyberOrderDto.setCryptoCredits(cryptoCredits);

        int orderId = cyberOrderService.saveCyberOrder(cyberOrderDto);

        boolean saved = orderId > 0;

        servletResponse.setContentType("text/html");

        servletResponse.getWriter().println(
                "<html>" +
                        "<head>" +
                        "<title>Cyberware Order Response</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +

                        "<body class='bg-light'>" +

                        "<div class='container mt-5'>" +
                        "<div class='row justify-content-center'>" +
                        "<div class='col-md-6'>" +

                        (saved ?
                                "<div class='alert alert-success text-center shadow'>" +
                                        "<h4>Cyberware Order Placed Successfully!</h4>" +
                                        "<p>Your cyberware order has been saved.</p>" +
                                        "<h5>Order ID: " + orderId + "</h5>" +
                                        "</div>" :

                                "<div class='alert alert-danger text-center shadow'>" +
                                        "<h4>Failed to Place Cyberware Order!</h4>" +
                                        "<p>Please try again.</p>" +
                                        "</div>") +

                        "<div class='text-center'>" +
                        "<a href='cyberware-order.html' class='btn btn-dark'>Go Back</a>" +
                        "</div>" +

                        "</div>" +
                        "</div>" +
                        "</div>" +

                        "</body>" +
                        "</html>"
        );
    }
}
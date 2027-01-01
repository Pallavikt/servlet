package com.xworkz.cothas;

import com.xworkz.cothas.dto.CyberOrderDto;
import com.xworkz.cothas.service.CyberOrderService;
import com.xworkz.cothas.service.impl.CyberOrderServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/cyberware")
public class CyberOrderServlet extends HttpServlet {

    CyberOrderDto cyberOrderDto = new CyberOrderDto();
    CyberOrderService cyberOrderService = new CyberOrderServiceImpl();

    public CyberOrderServlet() {
        System.out.println("CyberOrderServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        System.out.println("CyberOrderServlet inside service method");

        String runnerHandle = req.getParameter("runnerHandle");
        String implantName = req.getParameter("implantName");
        int humanityCost = Integer.parseInt(req.getParameter("humanityCost"));
        double cryptoCredits = Double.parseDouble(req.getParameter("cryptoCredits"));

        cyberOrderDto.setRunnerHandle(runnerHandle);
        cyberOrderDto.setImplantName(implantName);
        cyberOrderDto.setHumanityCost(humanityCost);
        cyberOrderDto.setCryptoCredits(cryptoCredits);

        int orderId = cyberOrderService.saveCyberOrder(cyberOrderDto);

        req.setAttribute("orderId", orderId);

        RequestDispatcher requestDispatcher =
                req.getRequestDispatcher("cyberware-order.jsp");

        requestDispatcher.forward(req, resp);
    }
}
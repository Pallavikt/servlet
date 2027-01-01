package com.xworkz.cothas;

import com.xworkz.cothas.dto.BountyBoardDto;
import com.xworkz.cothas.service.BountyBoardService;
import com.xworkz.cothas.service.impl.BountyBoardServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet(loadOnStartup = 1, urlPatterns = "/bounty")
public class BountyBoardServlet extends HttpServlet {

    BountyBoardDto bountyBoardDto = new BountyBoardDto();
    BountyBoardService bountyBoardService = new BountyBoardServiceImpl();

    public BountyBoardServlet() {
        System.out.println("BountyBoardServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("BountyBoardServlet inside service method");

        String monsterName = req.getParameter("monsterName");
        String dangerRank = req.getParameter("dangerRank");
        int rewardGold = Integer.parseInt(req.getParameter("rewardGold"));
        String lastSeenRegion = req.getParameter("lastSeenRegion");

        boolean aliveOnly = req.getParameter("aliveOnly") != null;

        Timestamp postedAt = new Timestamp(System.currentTimeMillis());

        bountyBoardDto.setMonsterName(monsterName);
        bountyBoardDto.setDangerRank(dangerRank);
        bountyBoardDto.setRewardGold(rewardGold);
        bountyBoardDto.setLastSeenRegion(lastSeenRegion);
        bountyBoardDto.setAliveOnly(aliveOnly);
        bountyBoardDto.setPostedAt(postedAt);

        boolean saved = bountyBoardService.saveBounty(bountyBoardDto);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("bounty-board.jsp");
        requestDispatcher.forward(req, resp);
    }
}
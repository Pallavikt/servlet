package com.xworkz.cothas;

import com.xworkz.cothas.dto.BountyBoardDto;
import com.xworkz.cothas.service.BountyBoardService;
import com.xworkz.cothas.service.impl.BountyBoardServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Timestamp;

@WebServlet(loadOnStartup = 1, urlPatterns = "/bounty")
public class BountyBoardServlet extends GenericServlet {

    private BountyBoardService bountyBoardService = new BountyBoardServiceImpl();

    public BountyBoardServlet() {
        System.out.println("BountyBoardServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Bounty Board Servlet Started");

        String monsterName = servletRequest.getParameter("monsterName");
        String dangerRank = servletRequest.getParameter("dangerRank");
        int rewardGold = Integer.parseInt(servletRequest.getParameter("rewardGold"));
        String lastSeenRegion = servletRequest.getParameter("lastSeenRegion");
        boolean aliveOnly = servletRequest.getParameter("aliveOnly") != null;

        Timestamp postedAt = new Timestamp(System.currentTimeMillis());

        BountyBoardDto bountyBoardDto = new BountyBoardDto();

        bountyBoardDto.setMonsterName(monsterName);
        bountyBoardDto.setDangerRank(dangerRank);
        bountyBoardDto.setRewardGold(rewardGold);
        bountyBoardDto.setLastSeenRegion(lastSeenRegion);
        bountyBoardDto.setAliveOnly(aliveOnly);
        bountyBoardDto.setPostedAt(postedAt);

        boolean saved = bountyBoardService.saveBounty(bountyBoardDto);

        servletResponse.setContentType("text/html");

        if (saved) {
            servletResponse.getWriter().println(
                    "<html><head><title>Success</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-success'>Bounty posted successfully!</div>" +
                            "<a href='bounty-board.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        } else {
            servletResponse.getWriter().println(
                    "<html><head><title>Failed</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Failed to post bounty!</div>" +
                            "<a href='bounty-board.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        }
    }
}
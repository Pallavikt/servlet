package com.xworkz.cothas;

import com.xworkz.cothas.dto.MediaItem;
import com.xworkz.cothas.service.MediaService;
import com.xworkz.cothas.service.impl.MediaServiceImpl;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/media")
public class MediaServlet extends HttpServlet {

    MediaItem mediaItem = new MediaItem();
    MediaService mediaService = new MediaServiceImpl();

    public MediaServlet() {
        System.out.println("MediaServlet Created");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        System.out.println("MediaServlet inside service method");

        String collectorName = req.getParameter("collectorName");
        String albumTitle = req.getParameter("albumTitle");
        int releaseYear = Integer.parseInt(req.getParameter("releaseYear"));
        String mediaFormat = req.getParameter("mediaFormat");
        String conditionGrade = req.getParameter("conditionGrade");

        mediaItem.setCollectorName(collectorName);
        mediaItem.setAlbumTitle(albumTitle);
        mediaItem.setReleaseYear(releaseYear);
        mediaItem.setMediaFormat(mediaFormat);
        mediaItem.setConditionGrade(conditionGrade);

        boolean saved = mediaService.save(mediaItem);

        req.setAttribute("saved", saved);

        RequestDispatcher requestDispatcher = req.getRequestDispatcher("media-item.jsp");
        requestDispatcher.forward(req, resp);
    }
}
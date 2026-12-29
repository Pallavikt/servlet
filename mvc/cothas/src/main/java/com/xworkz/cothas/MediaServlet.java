package com.xworkz.cothas;

import com.xworkz.cothas.dto.MediaItem;
import com.xworkz.cothas.service.MediaService;
import com.xworkz.cothas.service.impl.MediaServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(loadOnStartup = 1, urlPatterns = "/media")
public class MediaServlet extends GenericServlet {

    private MediaService mediaService = new MediaServiceImpl();

    public MediaServlet() {
        System.out.println("MediaServlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {

        System.out.println("Media Servlet Started");

        String collectorName = servletRequest.getParameter("collectorName");
        String albumTitle = servletRequest.getParameter("albumTitle");
        int releaseYear = Integer.parseInt(servletRequest.getParameter("releaseYear"));
        String mediaFormat = servletRequest.getParameter("mediaFormat");
        String conditionGrade = servletRequest.getParameter("conditionGrade");

        MediaItem item = new MediaItem();

        item.setCollectorName(collectorName);
        item.setAlbumTitle(albumTitle);
        item.setReleaseYear(releaseYear);
        item.setMediaFormat(mediaFormat);
        item.setConditionGrade(conditionGrade);

        boolean saved = mediaService.save(item);

        servletResponse.setContentType("text/html");

        if (saved) {
            servletResponse.getWriter().println(
                    "<html><head><title>Success</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-success'>Media listing saved successfully!</div>" +
                            "<a href='media-item.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        } else {
            servletResponse.getWriter().println(
                    "<html><head><title>Failed</title>" +
                            "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                            "</head><body class='container mt-5'>" +
                            "<div class='alert alert-danger'>Failed to save media listing!</div>" +
                            "<a href='media-item.html' class='btn btn-primary'>Go Back</a>" +
                            "</body></html>"
            );
        }
    }
}
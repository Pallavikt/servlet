package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Paths;

@WebServlet(urlPatterns = "/movie",loadOnStartup = 1)
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 1,
        maxFileSize = 1024 * 1024 * 10,
        maxRequestSize = 1024 * 1024 * 50)

public class MovieServlet extends GenericServlet {

    public MovieServlet(){
        System.out.println("Movie Servlet Created..");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service Inside Movie Servlet.");
        System.out.println();

        String movieName = servletRequest.getParameter("movieName");
        String genre = servletRequest.getParameter("genre");
        String language = servletRequest.getParameter("language");
        String rating = servletRequest.getParameter("rating");
        String ticketPrice = servletRequest.getParameter("ticketPrice");
        String is3D = servletRequest.getParameter("is3D");
        String releaseYear = servletRequest.getParameter("releaseYear");
        String director = servletRequest.getParameter("director");

        float convertRating = Float.parseFloat(rating);
        double convertTicketPrice = Double.parseDouble(ticketPrice);
        int convertedYear = Integer.parseInt(releaseYear);
        boolean convertedIs3D = Boolean.parseBoolean(is3D);

        HttpServletRequest httpServletRequest = (HttpServletRequest)servletRequest;
        Part filePart =  httpServletRequest.getPart("poster");

            String fileName = "images";
            if (filePart != null && filePart.getSize() > 0) {
                fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

                String contentType = filePart.getContentType();
                System.out.println("File Type: " + contentType);

                String uploadPath = System.getProperty("user.home") + File.separator + "Downloads";

                String fullPath = uploadPath + "/" + fileName;
                filePart.write(fullPath);
            }

        System.out.println("Movie: "+movieName);
        System.out.println("Genre: "+genre);
        System.out.println("Language: "+language);
        System.out.println("Rating: "+convertRating);
        System.out.println("Ticket Price: "+convertTicketPrice);
        System.out.println("Is 3D: " + convertedIs3D);
        System.out.println("Release Year: " + convertedYear);
        System.out.println("Director: " + director);

        PrintWriter printWriter = servletResponse.getWriter();
        if (convertTicketPrice <= 0) {
            printWriter.println("Ticket price must be greater than 0..");
        }

        if (convertRating < 0 || convertRating > 5) {
            printWriter.println("Rating must be between 0 and 10..");
        }

        printWriter.println("Movie Data Processed..File "+fileName);
    }
}
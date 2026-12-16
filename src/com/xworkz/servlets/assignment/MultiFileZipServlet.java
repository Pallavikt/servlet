package com.xworkz.servlets.assignment;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@WebServlet(urlPatterns = "/read-files-zip", loadOnStartup = 9)
public class MultiFileZipServlet extends GenericServlet {

    public MultiFileZipServlet() {
        System.out.println("MultiFileZip Servlet Created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        String[] fileNames = servletRequest.getParameterValues("fileName");

        if (fileNames == null || fileNames.length == 0) {
            servletResponse.getWriter().println("Please provide file names..");
            return;
        }

        try (ZipOutputStream zos = new ZipOutputStream(servletResponse.getOutputStream())) {
            for (String fileName : fileNames) {
                Path path = Paths.get("C:\\uploads\\" + fileName);
                if (Files.exists(path)) {
                    zos.putNextEntry(new ZipEntry(fileName));
                    Files.copy(path, zos);
                    System.out.println("Added to ZIP: " + fileName);
                }
            }
        }
    }
}

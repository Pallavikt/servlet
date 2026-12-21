package com.xworkz.userdata;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet(urlPatterns = "/product", loadOnStartup = 7)
public class ProductOrderServlet extends GenericServlet {

    public ProductOrderServlet() {
        System.out.println("ProductOrder servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("Service inside ProductOrder servlet");
        System.out.println("Customer Name: " + servletRequest.getParameter("customerName"));
        System.out.println("Email: " + servletRequest.getParameter("email"));
        System.out.println("Mobile No: " + servletRequest.getParameter("mobile"));
        System.out.println("Product Name: " + servletRequest.getParameter("productName"));
        System.out.println("Quantity: " + servletRequest.getParameter("quantity"));
        System.out.println("Size: " + servletRequest.getParameter("size"));
        System.out.println("Product Color: " + servletRequest.getParameter("color"));
        System.out.println("Delivery Date: " + servletRequest.getParameter("deliveryDate"));
        System.out.println("Delivery Time: " + servletRequest.getParameter("deliveryTime"));
        System.out.println("Address: " + servletRequest.getParameter("address"));
        System.out.println("PIN Code: " + servletRequest.getParameter("pincode"));
        System.out.println("Payment Mode: " + servletRequest.getParameter("paymentMode"));
        System.out.println("Coupon Code: " + servletRequest.getParameter("coupon"));
        System.out.println("Gift Wrap: " + servletRequest.getParameter("giftWrap"));
        System.out.println("Rating: " + servletRequest.getParameter("rating"));

        servletResponse.getWriter().println("Product Order Data Submitted Successfully..!");
    }
}

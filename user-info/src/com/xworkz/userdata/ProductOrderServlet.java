package com.xworkz.userdata;

import com.xworkz.userdata.dto.ProductOrderDto;
import com.xworkz.userdata.service.UserService;
import com.xworkz.userdata.service.impl.UserServiceImpl;

import javax.servlet.GenericServlet;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;
import java.sql.Date;
import java.sql.Time;
import java.time.LocalTime;

@WebServlet(urlPatterns = "/product", loadOnStartup = 1)
public class ProductOrderServlet extends GenericServlet {
    ProductOrderDto productDto = new ProductOrderDto();

    public ProductOrderServlet() {
        System.out.println("ProductOrderServlet servlet created");
    }

    @Override
    public void service(ServletRequest servletRequest, ServletResponse servletResponse)
            throws ServletException, IOException {

        String customerName = servletRequest.getParameter("customerName");
        String email = servletRequest.getParameter("email");
        String rawMobile = servletRequest.getParameter("mobile");
        long mobileNo = (rawMobile != null && !rawMobile.trim().isEmpty()) ? Long.parseLong(rawMobile.trim()) : 0L;
        String productName = servletRequest.getParameter("productName");
        String rawQuantity = servletRequest.getParameter("quantity");
        int quantity = (rawQuantity != null && !rawQuantity.trim().isEmpty()) ? Integer.parseInt(rawQuantity.trim()) : 0;
        String size = servletRequest.getParameter("size");
        String color = servletRequest.getParameter("color");
        String rawDeliveryDate = servletRequest.getParameter("deliveryDate");
        Date deliveryDate = (rawDeliveryDate != null && !rawDeliveryDate.trim().isEmpty())
                ? Date.valueOf(rawDeliveryDate.trim()) : null;
        String rawDeliveryTime = servletRequest.getParameter("deliveryTime");
        Time deliveryTime = (rawDeliveryTime != null && !rawDeliveryTime.trim().isEmpty())
                ? Time.valueOf(LocalTime.parse(rawDeliveryTime.trim())) : null;
        String address = servletRequest.getParameter("address");
        String rawPincode = servletRequest.getParameter("pincode");
        int pinCode = (rawPincode != null && !rawPincode.trim().isEmpty()) ? Integer.parseInt(rawPincode.trim()) : 0;
        String paymentMode = servletRequest.getParameter("paymentMode");
        String couponCode = servletRequest.getParameter("coupon");
        String rawGiftWrap = servletRequest.getParameter("giftWrap");
        boolean giftWrap = "true".equalsIgnoreCase(rawGiftWrap) || "on".equalsIgnoreCase(rawGiftWrap)
                || "yes".equalsIgnoreCase(rawGiftWrap);
        String rawRating = servletRequest.getParameter("rating");
        int rating = (rawRating != null && !rawRating.trim().isEmpty()) ? Integer.parseInt(rawRating.trim()) : 0;

        System.out.println("Customer Name: " + customerName);
        System.out.println("Email: " + email);
        System.out.println("Mobile No: " + mobileNo);
        System.out.println("Product Name: " + productName);
        System.out.println("Quantity: " + quantity);
        System.out.println("Size: " + size);
        System.out.println("Product Color: " + color);
        System.out.println("Delivery Date: " + deliveryDate);
        System.out.println("Delivery Time: " + deliveryTime);
        System.out.println("Address: " + address);
        System.out.println("PIN Code: " + pinCode);
        System.out.println("Payment Mode: " + paymentMode);
        System.out.println("Coupon Code: " + couponCode);
        System.out.println("Gift Wrap: " + giftWrap);
        System.out.println("Rating: " + rating);

        productDto.setCustomerName(customerName);
        productDto.setEmail(email);
        productDto.setMobile(mobileNo);
        productDto.setProductName(productName);
        productDto.setQuantity(quantity);
        productDto.setSize(size);
        productDto.setColor(color);
        productDto.setDeliveryDate(deliveryDate);
        productDto.setDeliveryTime(deliveryTime);
        productDto.setAddress(address);
        productDto.setPincode(pinCode);
        productDto.setPaymentMode(paymentMode);
        productDto.setCoupon(couponCode);
        productDto.setGiftWrap(giftWrap);
        productDto.setRating(rating);

        UserService userService = new UserServiceImpl();
        String save = userService.validateAndSave(productDto);
        System.out.println("Save Result: " + save);


        servletResponse.getWriter().println(
                "<!DOCTYPE html>" +
                        "<html>" +
                        "<head>" +
                        "<meta charset='UTF-8'>" +
                        "<meta name='viewport' content='width=device-width, initial-scale=1'>" +
                        "<title>ProductOrder</title>" +
                        "<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css' rel='stylesheet'>" +
                        "</head>" +
                        "<body class='bg-light'>" +
                        "<div class='container mt-5'>" +
                        "<div class='card shadow mx-auto' style='max-width:600px;'>" +
                        "<div class='card-body text-center p-5'>" +
                        "<h2 class='text-success'>Success!</h2>" +
                        "<p class='mt-3'>Product Order Data Submitted Successfully..!</p>" +
                        "<a href='index.html' class='btn btn-primary mt-3'>Back to Home</a>" +
                        "</div></div></div></body></html>"
        );
    }
}

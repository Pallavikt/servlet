package com.xworkz.userdata.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;
import java.sql.Time;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductOrderDto {

    private String customerName;
    private String email;
    private long mobile;
    private String productName;
    private int quantity;
    private String size;
    private String color;
    private Date deliveryDate;
    private Time deliveryTime;
    private String address;
    private int pincode;
    private String paymentMode;
    private String coupon;
    private boolean giftWrap;
    private int rating;
}

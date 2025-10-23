package com.example.razorpay.controller;


import com.example.razorpaydemo.service.RazorpayService;


import com.razorpay.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
@CrossOrigin("*")
public class PaymentController {

    @Autowired
    private RazorpayService razorpayService;


    @PostMapping("/createOrder")
    public String createOrder(@RequestBody Map<String, Object> data) throws Exception {
        int amount = Integer.parseInt(data.get("amount").toString());
        Order order = razorpayService.createOrder(amount);

        return order.toString(); 
    }
}

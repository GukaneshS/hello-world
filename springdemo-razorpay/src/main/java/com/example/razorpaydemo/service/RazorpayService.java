package com.example.razorpaydemo.service;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RazorpayService {

    @Value("${rzp_test_Ie0YZL6j5YP6ZZ}")
    private String razorpayKey;

    @Value("${6rGThVLXofSYW4ICZmx3gzuk}")
    private String razorpaySecret;

    public Order createOrder(int amount) throws Exception {
        RazorpayClient client = new RazorpayClient(razorpayKey, razorpaySecret);

        JSONObject orderRequest = new JSONObject();
        orderRequest.put("amount", amount * 100); 
        orderRequest.put("currency", "INR");
        orderRequest.put("receipt", "txn_" + System.currentTimeMillis());

        return client.orders.create(orderRequest);
    }
}

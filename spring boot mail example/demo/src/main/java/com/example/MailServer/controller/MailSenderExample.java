package com.example.MailServer.controller;

import com.example.MailServer.customer.Customer;
import com.example.MailServer.order.Order;
import com.example.MailServer.order.SimpleOrderManager;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MailSenderExample {
    SimpleOrderManager orderManager;

    public MailSenderExample(SimpleOrderManager simpleOrderManager){
        this.orderManager = simpleOrderManager;
    }

    @GetMapping("/send")
    public String sendMail(){
        Customer customer = new Customer("sakil","ahmed","sakil.ahmed@dsinnovators.com");
        Order order = new Order(123L,customer);
        orderManager.placeOrder(order);
        return "mail sent";
    }
}

package com.example.MailServer.config;

import com.example.MailServer.order.SimpleOrderManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

@Configuration
public class MailConfig {

    @Bean
    public MailSender mailSender() {

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost("smtp.gmail.com");
        mailSender.setPort(587);
        mailSender.setUsername("sakil390.28@gmail.com");
        mailSender.setPassword("lven czob ctbi yoru");

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        return mailSender;
    }


    @Bean
        // this is a template message that we can pre-load with default state
    SimpleMailMessage templateMessage() {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sakil390.28@gmail.com");
        message.setSubject("Your order");
        return message;
    }

    @Bean
    SimpleOrderManager orderManager(JavaMailSender mailSender, SimpleMailMessage templateMessage) {
        SimpleOrderManager orderManager = new SimpleOrderManager();
        orderManager.setMailSender(mailSender);
        orderManager.setTemplateMessage(templateMessage);
        return orderManager;
    }
}

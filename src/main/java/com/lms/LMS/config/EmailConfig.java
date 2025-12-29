package com.lms.LMS.config;

import com.lms.LMS.entities.Email;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.JavaMailSenderImpl;

import java.util.Properties;

public class EmailConfig {

    public static JavaMailSender createMailSender(Email emailConfig) {

        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();

        mailSender.setHost(emailConfig.getHostName());
        mailSender.setPort(emailConfig.getPort().intValue());
        mailSender.setUsername(emailConfig.getSentEmail());
        mailSender.setPassword(emailConfig.getPassword());

        Properties props = mailSender.getJavaMailProperties();

        // ✅ FORCE lowercase protocol
        props.put(
                "mail.transport.protocol",
                emailConfig.getProtocol() != null
                        ? emailConfig.getProtocol().toLowerCase()
                        : "smtp"
        );

        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }
}

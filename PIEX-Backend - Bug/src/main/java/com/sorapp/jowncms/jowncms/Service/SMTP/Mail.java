package com.sorapp.jowncms.jowncms.Service.SMTP;

import com.sorapp.jowncms.jowncms.Service.Users.Users_Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.Properties;

@Component
public class Mail
{

    //Send mail funtion start
    public void SendSimpleEmail(String to, String subject, String text)
    {
        try
        {
            JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
            mailSender.setHost("mail12.ezhostingserver.com");
            mailSender.setPort(587);

            mailSender.setUsername("noreply@boomcam.live");
            mailSender.setPassword(System.getenv().getOrDefault("SMTP_PASSWORD", ""));

            Properties props = mailSender.getJavaMailProperties();
            props.put("mail.transport.protocol", "smtp");
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.debug", "true");

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(text);
            message.setFrom("NoReply@boomcam.live");

            mailSender.send(message);
        }
        catch (Exception e)
        {

        }
    }
    //Send mail funtion end

}

package com.sorapp.jowncms.jowncms.Service.SMTP;

import org.springframework.mail.javamail.JavaMailSenderImpl;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.text.MessageFormat;
import java.util.Properties;

@Component
public class Mail {

    private JavaMailSenderImpl getMailSender() {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        mailSender.setHost("mail12.ezhostingserver.com");
        mailSender.setPort(587);
        mailSender.setUsername("noreply@piexchange.ca");
        mailSender.setPassword(System.getenv().getOrDefault("SMTP_PASSWORD", ""));

        Properties props = mailSender.getJavaMailProperties();
        props.put("mail.transport.protocol", "smtp");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.debug", "true");

        return mailSender;
    }

    // Send HTML email function with response
    public boolean SendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            JavaMailSenderImpl mailSender = getMailSender();

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // true indicates HTML
            helper.setFrom("NoReply@piexchange.ca");

            mailSender.send(message);
            return true; // Success
        } catch (MessagingException e) {
            System.out.println("Send Error : "+e.getMessage());
            return false; // Failure
        }
    }


    // Send verify mail with HTML template and response
    public boolean SendVerifyEmail(String to, String code) {
        try {
            // HTML template for verification email
            String htmlTemplate = """
        <!DOCTYPE html>
        <html lang="en-US">
        <head>
            <meta charset="utf-8">
        </head>
        <body>
            <div style="width: 100%;background-color: #FFF;">
                <table border="0" cellpadding="0" cellspacing="0" style="text-align:center;min-width:640px;width:100%;margin:0;padding:0" bgcolor="#fafafa">
                    <tbody>
                        <tr>
                            <td style="font-family:Helvetica Neue,Helvetica,Arial,sans-serif;height:4px;font-size:4px;line-height:4px;background: #ff6209;"></td>
                        </tr>
                        <tr>
                            <td style="font-family:Helvetica Neue,Helvetica,Arial,sans-serif;font-size:13px;line-height:1.6;color:#5c5c5c;padding:25px 0">
                                <img src="https://piexchange.ca/Assets/Application/images/logo-head%20(3).png" width="205" height="50" class="CToWUd" data-bit="iit">
                            </td>
                        </tr>
                        <tr>
                            <td style="font-family:Helvetica Neue,Helvetica,Arial,sans-serif">
                                <table border="0" cellpadding="0" cellspacing="0" class="m_-4132251489111222646wrapper" style="width:640px;border-collapse:separate;border-spacing:0;margin:0 auto">
                                    <tbody>
                                        <tr>
                                            <td class="m_-4132251489111222646wrapper-cell" style="font-family:Helvetica Neue,Helvetica,Arial,sans-serif;border-radius:3px;overflow:hidden;padding:18px 25px;border:1px solid #ededed" align="left" bgcolor="#fff">
                                                <table border="0" cellpadding="0" cellspacing="0" style="width:100%;border-collapse:separate;border-spacing:0">
                                                    <tbody>
                                                        <tr>
                                                            <td>
                                                                <div style="color:#1f1f1f;line-height:1.25em;max-width:400px;margin:0 auto" align="center">
                                                                    <h3>PIEX Verification Code</h3>
                                                                    <p style="font-size:0.9em">Your PIEX verification code is :</p>
                                                                    <div style="width:207px;height:53px;background-color:#f0f0f0;line-height:53px;font-weight:700;font-size:1.5em;color:#303030;margin:26px 0">{0}</div>
                                                                    <p style="font-size:0.75em">If you did not request this, please ignore this email.</p>
                                                                </div>
                                                            </td>
                                                        </tr>
                                                    </tbody>
                                                </table>
                                            </td>
                                        </tr>
                                    </tbody>
                                </table>
                            </td>
                        </tr>
                        <tr>
                            <td>
                                <div style="height: 75px;"></div>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </body>
        </html>
        """;

            String formattedHtml = MessageFormat.format(htmlTemplate, code);
            return SendHtmlEmail(to, "PIEX Verify Email", formattedHtml);

        } catch (Exception e) {
            System.out.println("EEEE : "+e.getMessage());
            return false;
        }
    }

    // Plain text email with response
    public boolean SendSimpleEmail(String to, String subject, String text) {
        try {
            JavaMailSenderImpl mailSender = getMailSender();

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, false, "UTF-8");

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(text, false); // false indicates plain text
            helper.setFrom("NoReply@piexchange.ca");

            mailSender.send(message);
            return true;
        } catch (MessagingException e) {
            e.printStackTrace();
            return false;
        }
    }
}
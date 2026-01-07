package utility;

import jakarta.mail.*;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import entity.User;

import java.util.Properties;

public class EmailUtility {

    public static void sendEmail(String reciverEmail, User user) {

//        final String username = "chitsuhlaing.cshta@gmail.com"; // Mail Server
//        final String password = "jlqz plzw rajp fmsq"; // App password
        final String username = "hsanwinaung440@gmail.com"; // Mail Server
        final String password = "gtnq ajbe vmop trxl"; // App password

        Properties prop = new Properties();
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true"); // TLS

        Session session = Session.getInstance(prop,
            new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(username, password);
                }
            });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(
                Message.RecipientType.TO,
                InternetAddress.parse(reciverEmail)
            );
            message.setSubject("Welcome To Login");
            message.setText("Dear " + user.getUserName()
                    + ",\n\nYour registration is successful!"
                    + "\nYou can now login with your username: " + user.getUserName()
                    + " or email: " + user.getEmail());
            
            Transport.send(message);

            System.out.println("Email sent successfully");

        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}

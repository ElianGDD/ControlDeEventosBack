package com.RisosuIT.EDesalesPrueba3SeptiembreBACKEND.DAO;

import jakarta.mail.internet.MimeMessage;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendPasswordResetEmail(String toEmail, String token) {
        String resetUrl = "http://localhost:8081/Usuario/Resetear/Password";
        String paramName = "token";
        String subject = "Restablecer contraseña con token: ";
        String encodedToken = URLEncoder.encode(token, StandardCharsets.UTF_8);
        String url = resetUrl + "?" + paramName + "=" + encodedToken;
        String message = "Haz clic en el siguiente enlace para restablecer tu contraseña: " + url
                + " con token: " + token;

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setTo(toEmail);
        mailMessage.setSubject(subject);
        mailMessage.setText(message);

        mailSender.send(mailMessage);
    }

    public void sendEmailConfirmUser(String email, String token) {
        String confirmURL = "http://localhost:8081/Usuario/GetUsuarioValidado?email="
                + email
                + "&token=" + token;

        String subject = "Confirma tu cuenta";

        String htmlContent = "<html>"
                + "<body>"
                + "<h2>Hola, " + email + "</h2>"
                + "<p>Haz clic en el siguiente botón para confirmar tu cuenta:</p>"
                + "<a href=\"" + confirmURL + "\" style=\""
                + "display:inline-block;"
                + "padding:10px 20px;"
                + "background-color:#4CAF50;"
                + "color:white;"
                + "text-decoration:none;"
                + "border-radius:5px;"
                + "font-family:sans-serif;"
                + "font-size:14px;"
                + "\">Confirmar cuenta</a>"
                + "<p>Si no solicitaste esto, puedes ignorar este mensaje.</p>"
                + "</body>"
                + "</html>";

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(email);
            helper.setSubject(subject);
            helper.setText(htmlContent, true);

            mailSender.send(message);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

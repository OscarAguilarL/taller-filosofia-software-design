package deepmodules;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EnviarEmail {

    public void enviarCorreo(String servidor, int puerto, String usuario, String contraseña,
                             String destinatario, String asunto, String cuerpo) throws Exception {
        // Configurar conexión SMTP
        Properties props = new Properties();
        props.put("mail.smtp.host", servidor);
        props.put("mail.smtp.port", puerto);
        props.put("mail.smtp.auth", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(usuario, contraseña);
                    }
                });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(usuario));
        message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
        message.setSubject(asunto);
        message.setText(cuerpo);
        Transport.send(message);
    }

}

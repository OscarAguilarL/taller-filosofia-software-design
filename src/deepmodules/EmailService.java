package deepmodules;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.util.Properties;

public class EmailService {

    private final String servidor = "smtp.miempresa.com";
    private final int puerto = 587;
    private final String usuario = "noreply@miempresa.com";
    private final String contraseña = "claveSegura";

    public void enviar(String destinatario, String asunto, String cuerpo) {
        // Aquí se maneja toda la lógica de conexión y envío internamente
        try {
            // Configuración interna oculta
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

        } catch (Exception e) {
            System.err.println("Error al enviar correo: " + e.getMessage());
        }
    }
}

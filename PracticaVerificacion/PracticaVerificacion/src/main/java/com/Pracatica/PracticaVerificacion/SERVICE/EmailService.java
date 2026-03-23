package com.Pracatica.PracticaVerificacion.SERVICE;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreoVerificacion(String destinatario, String token) {

        try {
            String link = "http://localhost:8081/usuario/verificar?token=" + token;

            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setTo(destinatario);
            helper.setSubject("🔐 Verifica tu cuenta");
            String contenidoHtml = """
                <!DOCTYPE html>
                <html>
                <head>
                    <meta charset="UTF-8">
                    <title>Verifica tu cuenta</title>
                </head>
                <body style="
                    margin: 0;
                    padding: 0;
                    background-color: #f4f6f8;
                    font-family: Arial, Helvetica, sans-serif;
                ">
                    <table width="100%%" cellpadding="0" cellspacing="0" style="padding: 30px 0;">
                        <tr>
                            <td align="center">
                                <table width="600" cellpadding="0" cellspacing="0" style="
                                    background-color: #ffffff;
                                    border-radius: 10px;
                                    box-shadow: 0 8px 20px rgba(0,0,0,0.1);
                                    overflow: hidden;
                                ">
                                    <!-- HEADER -->
                                    <tr>
                                        <td style="
                                            background: linear-gradient(135deg, #4e73df, #1cc88a);
                                            color: white;
                                            padding: 25px;
                                            text-align: center;
                                        ">
                                            <h1 style="margin: 0; font-size: 24px;">
                                                🔐 Verificación de cuenta
                                            </h1>
                                        </td>
                                    </tr>
                                    <!-- BODY -->
                                    <tr>
                                        <td style="padding: 30px; color: #444;">
                                            <h2 style="margin-top: 0; color: #333;">
                                                ¡Bienvenido!
                                            </h2>
                                            <p style="font-size: 15px; line-height: 1.6;">
                                                Gracias por registrarte en nuestro sistema.
                                                Para completar tu registro y activar tu cuenta,
                                                es necesario verificar tu correo electrónico.
                                            </p>
                                            <div style="text-align: center; margin: 35px 0;">
                                                <a href="%s"
                                                   style="
                                                       display: inline-block;
                                                       background: linear-gradient(135deg, #4e73df, #1cc88a);
                                                       color: green;
                                                       padding: 14px 30px;
                                                       text-decoration: none;
                                                       border-radius: 6px;
                                                       font-size: 16px;
                                                       font-weight: bold;
                                                   ">
                                                    ✅ Verificar cuenta
                                                </a>
                                            </div>
                                            <p style="font-size: 14px; color: #666;">
                                                Este enlace tiene una vigencia de 5 minutos.
                                                Si no verificas tu cuenta dentro del tiempo indicado,
                                                deberás solicitar uno nuevo.
                                            </p>
                                            <p style="font-size: 13px; color: #888;">
                                                Si tú no realizaste este registro, puedes ignorar este correo
                                                de forma segura.
                                            </p>
                                        </td>
                                    </tr>
                                    <!-- FOOTER -->
                                    <tr>
                                        <td style="
                                            background-color: #f1f3f5;
                                            padding: 15px;
                                            text-align: center;
                                            font-size: 12px;
                                            color: #999;
                                        ">
                                            © 2026 Sistema de Verificación<br>
                                            Este es un correo automático, por favor no respondas.
                                        </td>
                                    </tr>
                                </table>
                            </td>
                        </tr>
                    </table>
                </body>
                </html>
                """.formatted(link);

            helper.setText(contenidoHtml, true);

            mailSender.send(message);

            System.out.println("📧 Correo de verificación enviado a: " + destinatario);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
}


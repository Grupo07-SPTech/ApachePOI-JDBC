package com.growthmap.notificacao;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

public class ServicoEmail {

    // variaveis vindo do .env
    private final String remetente = System.getenv("EMAIL_REMETENTE");
    private final String senhaApp = System.getenv("EMAIL_SENHA");

    public void enviarNotificacaoSucesso(String destinatario, String nomeArquivo) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(remetente, senhaApp);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(remetente));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinatario));
            message.setSubject("Growthmap - Extração concluída com sucesso!");

            String corpoHtml = """
                <h2>Extração Finalizada</h2>
                <p>Olá! A leitura e extração dos dados do arquivo <b>%s</b> via Apache POI foi concluída com sucesso.</p>
                <p>Os dados já estão disponíveis na plataforma Growthmap.</p>
                """.formatted(nomeArquivo);

            message.setContent(corpoHtml, "text/html; charset=utf-8");
            Transport.send(message);

            System.out.println("E-mail de notificação enviado para: " + destinatario);

        } catch (MessagingException e) {
            System.err.println("Extração concluída, mas falhou ao enviar e-mail: " + e.getMessage());
        }
    }

}

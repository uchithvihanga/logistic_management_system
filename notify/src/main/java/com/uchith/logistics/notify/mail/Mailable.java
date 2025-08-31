package com.uchith.logistics.notify.mail;

import com.uchith.logistics.notify.exception.EmptyEmailException;
import com.uchith.logistics.notify.impl.MailServiceBean;
import com.uchith.logistics.notify.util.Env;
import io.rocketbase.mail.EmailTemplateBuilder;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.EJB;
import jakarta.ejb.Remote;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;

import java.io.Serializable;

@Remote
public abstract class Mailable implements Runnable, Serializable {
    @EJB
    private MailServiceBean mailServiceBean;
    private EmailTemplateBuilder.EmailTemplateConfigBuilder templateBuilder;
    @PostConstruct
    public void init(){
        templateBuilder = EmailTemplateBuilder.builder();
    }
    @Override
    public void run() {
        try {
            Session session = Session.getInstance(mailServiceBean.getProperties(), mailServiceBean.getAuthenticator());
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(Env.get("app.mail")));
            build(message);
            if(message.getRecipients(Message.RecipientType.TO).length > 0){
                Transport.send(message);
            }else{
                throw new EmptyEmailException("Email must not be empty");
            }
        }catch (Exception e){

        }
    }
    public abstract void build(Message message)throws MessagingException;
    public EmailTemplateBuilder.EmailTemplateConfigBuilder getEmailTemplateBuilder(){
        return templateBuilder;
    }
}

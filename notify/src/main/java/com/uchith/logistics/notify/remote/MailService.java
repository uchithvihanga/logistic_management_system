package com.uchith.logistics.notify.remote;

import com.uchith.logistics.notify.mail.Mailable;
import jakarta.ejb.Remote;
import jakarta.mail.Authenticator;

import java.util.Properties;

@Remote
public interface MailService {
    void start();
    void sendMail(Mailable mailable);
    Properties getProperties();
    void shutdown();
}

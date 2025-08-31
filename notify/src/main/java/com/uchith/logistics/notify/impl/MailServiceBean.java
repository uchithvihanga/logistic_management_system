package com.uchith.logistics.notify.impl;

import com.uchith.logistics.notify.mail.Mailable;
import com.uchith.logistics.notify.remote.MailService;
import com.uchith.logistics.notify.util.Env;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.mail.Authenticator;
import jakarta.mail.PasswordAuthentication;

import java.util.Properties;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Singleton
public class MailServiceBean implements MailService {
    private ThreadPoolExecutor executor;
    private Properties properties = new Properties();
    private Authenticator authenticator;
    private BlockingQueue<Runnable> blockingQueue = new LinkedBlockingQueue<>();
    @PostConstruct
    public void init(){
        properties.put("mail.smtp.auth","true");
        properties.put("mail.smtp.starttls.enable","true");
        properties.put("mail.smtp.host", Env.get("mail.host"));
        properties.put("mail.smtp.port",Env.get("mail.port"));
    }
    @Override
    public void start() {
        authenticator = new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(Env.get("mail.username"),Env.get("mail.password"));
            }
        };

        executor = new ThreadPoolExecutor(2,5,5, TimeUnit.SECONDS,blockingQueue,
                new ThreadPoolExecutor.AbortPolicy());
        executor.prestartAllCoreThreads();
    }

    @Override
    public void sendMail(Mailable mailable) {
        blockingQueue.offer(mailable);
    }

    public Authenticator getAuthenticator() {
        return authenticator;
    }

    @Override
    public Properties getProperties() {
        return properties;
    }

    @Override
    public void shutdown() {
        if(executor != null)
            executor.shutdown();
    }
}

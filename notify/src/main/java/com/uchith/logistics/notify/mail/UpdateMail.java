package com.uchith.logistics.notify.mail;

import com.uchith.logistics.data.entity.Shipment;
import io.rocketbase.mail.model.HtmlTextEmail;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

public class UpdateMail extends Mailable{
    private Shipment shipment;
    public UpdateMail(Shipment shipment){
        this.shipment = shipment;
    }


    @Override
    public void build(Message message) throws MessagingException {
        message.setRecipient(Message.RecipientType.TO,new InternetAddress(this.shipment.getUser().getEmail()));
        message.setSubject("Update about yor shipment");

        HtmlTextEmail email = getEmailTemplateBuilder()
                .header()
                .text("Hello, "+shipment.getUser().getFirstName())
                .text("This email about new updates about your shipment: "+shipment.getId())
                .text("Your shipment is now arrived to "+shipment.getCurrentPlace())
                .build();

        message.setContent(email.getHtml(),"text/html");
    }
}

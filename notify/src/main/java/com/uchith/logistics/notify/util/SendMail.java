package com.uchith.logistics.notify.util;

import com.uchith.logistics.data.entity.Shipment;
import com.uchith.logistics.data.exception.ShipmentNotFoundException;
import com.uchith.logistics.data.remote.ShipmentService;
import com.uchith.logistics.log.remote.Log;
import com.uchith.logistics.log.type.LogType;
import com.uchith.logistics.notify.mail.UpdateMail;
import com.uchith.logistics.notify.remote.MailService;
import jakarta.ejb.EJB;

import java.util.List;

public class SendMail {
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-logisticsData-1.0/ShipmentServiceBean")
    private static ShipmentService shipmentService;
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-notify-1.0/MailServiceBean")
    private static MailService mailService;
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-log-1.0/LogImpl!com.uchith.logistics.log.remote.Log")
    private static Log log;

    public static void send(){
        try{
            List<Shipment> updates = shipmentService.getUpdates();
            if(updates != null){
                for(Shipment shipment : updates){
                    UpdateMail mail = new UpdateMail(shipment);
                    mailService.sendMail(mail);
                }
                log.log(LogType.INFO,"Update mails are added to mail queue");
            }

        }catch (ShipmentNotFoundException e){
            log.log(LogType.ERROR,e.getMessage());
        }catch (NullPointerException e){
            try{
                log.log(LogType.INFO,"Error occurred while checking updates");

            }catch (Exception ex){

            }
        }catch (Exception e){

        }
    }
}

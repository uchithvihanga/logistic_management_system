package com.uchith.logistics.notify.timer;

import com.uchith.logistics.notify.util.SendMail;
import jakarta.ejb.*;

@Stateless
public class NotifyTimer {
    @Schedule(hour = "*", minute = "*", second = "*/10")
    public void checkUpdates(Timer timer){
       SendMail.send();
    }
}

package com.uchith.logistics.log.remote;

import com.uchith.logistics.log.type.LogType;
import jakarta.ejb.Remote;

@Remote
public interface Log {
    void log(LogType type, String message);
}

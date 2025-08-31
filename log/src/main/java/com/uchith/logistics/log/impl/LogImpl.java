package com.uchith.logistics.log.impl;

import com.uchith.logistics.log.remote.Log;
import com.uchith.logistics.log.type.LogType;
import jakarta.ejb.Singleton;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


@Singleton
public class LogImpl implements Log{
    private final Logger LOGGER = LogManager.getLogger("app");
    @Override
    public void log(LogType type, String message) {
        switch (type){
            case INFO:
                LOGGER.info(message);
                break;
            case WARNING:
                LOGGER.warn(message);
                break;
            case ERROR:
                LOGGER.error(message);
                break;
        }

    }
}

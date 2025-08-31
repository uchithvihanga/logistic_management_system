package com.uchith.logistics.notify.util;

import java.io.InputStream;
import java.util.Properties;

public class Env {
    private static Properties properties = new Properties();
    static {
        try{
            InputStream stream = Env.class.getClassLoader().getResourceAsStream("mail.properties");
            properties.load(stream);
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    public static String get(String key){
        return properties.getProperty(key);
    }
}

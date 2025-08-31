package com.uchith.logistics.web.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletInputStream;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class JsonConvert {
    private ServletInputStream inputStream;
    public JsonConvert(ServletInputStream inputStream){
        this.inputStream = inputStream;
    }
    public Object convert(Class clz ){
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.inputStream));
        String json = "";
        if(bufferedReader != null){
            try {
                json = bufferedReader.readLine();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        ObjectMapper mapper = new ObjectMapper();
        try {
            return mapper.readValue(json, clz);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}

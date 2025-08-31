package com.uchith.logistics.auth.util;

import java.math.BigInteger;
import java.security.MessageDigest;

public class PasswordEncrypt {
    public static String encrypt(String password){
        String sha256 = "";
        try{
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            digest.update(password.getBytes(),0,password.length());
            BigInteger integer = new BigInteger(1,digest.digest());
            sha256 = integer.toString(16);
            return sha256;
        }catch (Exception e){
            return null;
        }
    }
}

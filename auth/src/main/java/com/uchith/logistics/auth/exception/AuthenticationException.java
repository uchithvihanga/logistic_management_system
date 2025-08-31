package com.uchith.logistics.auth.exception;

import jakarta.ejb.EJBException;

public class AuthenticationException extends EJBException {
    public AuthenticationException(String message){
        super(message);
    }
}

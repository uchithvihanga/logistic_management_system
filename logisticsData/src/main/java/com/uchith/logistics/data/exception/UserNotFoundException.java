package com.uchith.logistics.data.exception;

import jakarta.ejb.EJBException;
import jakarta.ejb.Remote;

@Remote
public class UserNotFoundException extends EJBException {
    public UserNotFoundException(String message){
        super(message);
    }
}

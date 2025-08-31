package com.uchith.logistics.notify.exception;

import jakarta.ejb.EJBException;

public class EmptyEmailException extends EJBException {
    public EmptyEmailException(String message){
        super(message);
    }
}

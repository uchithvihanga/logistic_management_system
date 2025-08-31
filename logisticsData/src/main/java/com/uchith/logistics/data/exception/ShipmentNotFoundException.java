package com.uchith.logistics.data.exception;

import jakarta.ejb.EJBException;

public class ShipmentNotFoundException extends EJBException {
    public ShipmentNotFoundException(String message){
        super(message);
    }
}

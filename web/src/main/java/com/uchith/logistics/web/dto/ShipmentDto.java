package com.uchith.logistics.web.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShipmentDto {
    private Long id;
    private String fromLine1;
    private String fromLine2;
    private String fromCity;
    private String fromState;
    private String fromCountry;
    private String toLine1;
    private String toLine2;
    private String toCity;
    private String toState;
    private String toCountry;
    private String currentPlace;
    private String nextPlace;
}

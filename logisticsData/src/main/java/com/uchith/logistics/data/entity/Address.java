package com.uchith.logistics.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "address")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String line1;
    private String line2;
    private String city;
    private String state;
    private String country;
    @OneToMany(mappedBy = "from")
    private List<Shipment> fromShipments;
    @OneToMany(mappedBy = "to")
    private List<Shipment> toShipments;

}

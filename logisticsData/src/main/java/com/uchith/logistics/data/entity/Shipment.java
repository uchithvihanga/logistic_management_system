package com.uchith.logistics.data.entity;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Entity
@Table(name = "shipment")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Shipment extends BaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(cascade = CascadeType.ALL)
    private Address from;
    @ManyToOne(cascade = CascadeType.ALL)
    private Address to;
    @ManyToOne
    private User user;
    private Boolean updates;
    private String currentPlace;
    private String nextPlace;
}

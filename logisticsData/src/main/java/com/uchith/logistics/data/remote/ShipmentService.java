package com.uchith.logistics.data.remote;

import com.uchith.logistics.data.entity.Shipment;
import jakarta.ejb.Remote;

import java.util.List;

@Remote
public interface ShipmentService {
    void addShipment(Shipment shipment);
    List<Shipment> getAll();
    void updateShipment(Shipment shipment);
    Shipment getById(Long id);
    List<Shipment> getByUser(Long id);
    List<Shipment> getUpdates();
}

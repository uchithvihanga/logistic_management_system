package com.uchith.logistics.data.impl;

import com.uchith.logistics.data.entity.Shipment;
import com.uchith.logistics.data.exception.ShipmentNotFoundException;
import com.uchith.logistics.data.interceptor.SuggestionInterceptor;
import com.uchith.logistics.data.interceptor.TrafficInterceptor;
import com.uchith.logistics.data.interceptor.WeatherInterceptor;
import com.uchith.logistics.data.remote.ShipmentService;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.*;
import jakarta.interceptor.Interceptors;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Stateless
public class ShipmentServiceBean implements ShipmentService {
    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @RolesAllowed({"ADMIN","STAFF"})
    public void addShipment(Shipment shipment) {
        entityManager.persist(shipment);
    }

    @Override
    public List<Shipment> getAll() {
        try{
            return entityManager.createQuery("select s from Shipment s", Shipment.class).getResultList();
        }catch (NoResultException e){
            throw new ShipmentNotFoundException("There are no shipments yet...!");
        }
    }


    @Override
    @RolesAllowed({"ADMIN","STAFF"})
    @Interceptors({
            TrafficInterceptor.class,
            WeatherInterceptor.class,
            SuggestionInterceptor.class
    })
    public void updateShipment(Shipment shipment) {
        shipment.setUpdates(true);
        entityManager.merge(shipment);
    }

    @Override
    @RolesAllowed({"ADMIN","STAFF","USER"})
    public Shipment getById(Long id) {
        try{
            Shipment shipment = entityManager.find(Shipment.class,id);
            if(shipment != null){
                return shipment;
            }
            throw new ShipmentNotFoundException("There is no shipment under ID: "+id);
        }catch (NoResultException e){
            throw new ShipmentNotFoundException("There is no shipment under ID: "+id);
        }
    }

    @Override
    @RolesAllowed({"ADMIN","STAFF","USER"})
    public List<Shipment> getByUser(Long id) {
        try{
            List<Shipment> shipments = entityManager.createQuery("select s from Shipment s where s.user.id=:id", Shipment.class)
                    .setParameter("id",id)
                    .getResultList();
            if(shipments.size() > 0)
                return shipments;
            throw new ShipmentNotFoundException("There are no any shipment for user id: "+id);
        }catch (NoResultException e){
            throw new ShipmentNotFoundException("There are no any shipment for user id: "+id);
        }
    }
    @PermitAll
    public List<Shipment> getUpdates(){
        try {
            List<Shipment> shipments = entityManager.createQuery("select s from Shipment s where s.updates=:status", Shipment.class)
                    .setParameter("status",true)
                    .getResultList();
            if(shipments != null) {
                for (Shipment shipment : shipments) {
                    shipment.setUpdates(false);
                    updateShipment(shipment);
                }
                return shipments;
            }
            throw new ShipmentNotFoundException("There are no updates.");
        }catch (NoResultException e){
            throw new ShipmentNotFoundException("There are no updates.");
        }
    }
}

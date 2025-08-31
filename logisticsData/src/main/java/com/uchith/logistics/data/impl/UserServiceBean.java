package com.uchith.logistics.data.impl;

import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.exception.UserNotFoundException;
import com.uchith.logistics.data.remote.UserService;
import jakarta.annotation.security.PermitAll;
import jakarta.annotation.security.RolesAllowed;
import jakarta.ejb.Stateless;
import jakarta.ejb.TransactionManagement;
import jakarta.ejb.TransactionManagementType;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.*;

@Stateless
@TransactionManagement(TransactionManagementType.BEAN)
public class UserServiceBean implements UserService {
    @PersistenceContext
    private EntityManager entityManager;
    @Inject
    private UserTransaction transaction;
    @Override
    @RolesAllowed({"ADMIN","STAFF"})
    public void save(User user) {
        try {
            transaction.begin();
            entityManager.persist(user);
            transaction.commit();
        } catch (Exception e) {
            try {
                transaction.rollback();
            } catch (SystemException ex) {
                throw new RuntimeException(ex);
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    @RolesAllowed({"ADMIN","STAFF"})
    public void update(User user) {
        try{
        transaction.begin();
        entityManager.merge(user);
            transaction.commit();
        }catch (Exception e){
            try {
                transaction.rollback();
            } catch (SystemException ex) {
                throw new RuntimeException(ex);
            }
            throw new RuntimeException(e);
        }
    }

    @Override
    @PermitAll
    public User findByEmailAndPassword(String email, String password){
        try {
            User user = entityManager.createQuery("select u from User u where u.email=:email and u.password=:password", User.class)
                    .setParameter("email",email)
                    .setParameter("password",password)
                    .getSingleResult();
            if(user != null)
                return user;
            throw new UserNotFoundException("User not found for email: "+email+" and password: ******");
        }catch (NoResultException e){
            throw new UserNotFoundException("User not found for email: "+email+" and password: ******");
        }
    }

    @Override
    @PermitAll
    public User findById(Long id) {
        try {
            User user = entityManager.find(User.class,id);
            if(user != null)
                return user;
            throw new UserNotFoundException("User not found for ID: "+id);
        }catch (NoResultException e){
            throw new UserNotFoundException("User not found for ID: "+id);
        }
    }

    @Override
    @PermitAll
    public User findByEmail(String email) {
        try {
            User user = entityManager.createQuery("select u from User u where u.email=:email", User.class)
                    .setParameter("email",email)
                    .getSingleResult();
            if(user != null)
                return user;
            throw new UserNotFoundException("User not found for email: "+email);
        }catch (NoResultException e){
            throw new UserNotFoundException("User not found for email: "+email);
        }
    }
}

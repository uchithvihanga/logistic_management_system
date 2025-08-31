package com.uchith.logistics.auth.impl;

import com.uchith.logistics.auth.remote.Register;
import com.uchith.logistics.auth.util.PasswordEncrypt;
import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.remote.UserService;
import jakarta.ejb.*;


@Stateless
public class RegisterImpl implements Register {
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-logisticsData-1.0/UserServiceBean")
    private UserService userService;
    @Override
    public void register(User user) {
        String encrypt = PasswordEncrypt.encrypt(user.getPassword());
        user.setPassword(encrypt);
        userService.save(user);
    }
}

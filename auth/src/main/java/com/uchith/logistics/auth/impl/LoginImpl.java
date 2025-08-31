package com.uchith.logistics.auth.impl;

import com.uchith.logistics.auth.exception.AuthenticationException;
import com.uchith.logistics.auth.remote.Login;
import com.uchith.logistics.auth.util.PasswordEncrypt;
import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.exception.UserNotFoundException;
import com.uchith.logistics.data.impl.UserServiceBean;
import com.uchith.logistics.data.remote.UserService;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

@Stateless
public class LoginImpl implements Login {
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-logisticsData-1.0/UserServiceBean")
    private UserService userService;
    @Override
    public User login(String email, String password) {
        try{
            User user = userService.findByEmailAndPassword(email, PasswordEncrypt.encrypt(password));
            if(user != null)
                return user;
            throw new AuthenticationException("Invalid email or password...!");
        }catch (UserNotFoundException e){
            throw new AuthenticationException("Invalid email or password...!");
        }
    }
}

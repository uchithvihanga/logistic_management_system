package com.uchith.logistics.data.remote;

import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.exception.UserNotFoundException;
import jakarta.ejb.Remote;

@Remote
public interface UserService {
    void save(User user);
    void update(User user);
    User findByEmailAndPassword(String email, String password);
    User findById(Long id);
    User findByEmail(String email);
}

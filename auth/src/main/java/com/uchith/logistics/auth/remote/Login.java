package com.uchith.logistics.auth.remote;

import com.uchith.logistics.data.entity.User;
import jakarta.ejb.Remote;

@Remote
public interface Login {
    User login(String email, String password);
}

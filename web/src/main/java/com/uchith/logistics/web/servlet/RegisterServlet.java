package com.uchith.logistics.web.servlet;

import com.uchith.logistics.auth.remote.Register;
import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.entity.enums.UserType;
import com.uchith.logistics.web.dto.UserDto;
import com.uchith.logistics.web.util.JsonConvert;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-auth-1.0/RegisterImpl!com.uchith.logistics.auth.remote.Register")
    private Register register;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        JsonConvert convert = new JsonConvert(req.getInputStream());
        UserDto dto = (UserDto) convert.convert(UserDto.class);

        User user = User.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .email(dto.getEmail())
                .userType(UserType.USER)
                .password(dto.getPassword())
                .build();
        register.register(user);
    }
}

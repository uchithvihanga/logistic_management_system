package com.uchith.logistics.web.servlet;

import com.uchith.logistics.auth.exception.AuthenticationException;
import com.uchith.logistics.auth.remote.Login;
import com.uchith.logistics.data.entity.User;
import com.uchith.logistics.data.entity.enums.UserType;
import com.uchith.logistics.data.exception.UserNotFoundException;
import com.uchith.logistics.log.remote.Log;
import com.uchith.logistics.log.type.LogType;
import com.uchith.logistics.web.dto.UserDto;
import com.uchith.logistics.web.util.JsonConvert;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-auth-1.0/LoginImpl!com.uchith.logistics.auth.remote.Login")
    private Login login;

    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-log-1.0/LogImpl!com.uchith.logistics.log.remote.Log")
    private Log log;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try{
            JsonConvert convert = new JsonConvert(req.getInputStream());
            UserDto dto = (UserDto) convert.convert(UserDto.class);
            User user = login.login(dto.getEmail(), dto.getPassword());
            switch (user.getUserType()){
                case ADMIN:
                    req.login("ADMIN","admin1234");
                    req.getSession().setAttribute("type",UserType.ADMIN.toString());
                    break;
                case STAFF:
                    req.login("STAFF","staff1234");
                    req.getSession().setAttribute("type",UserType.STAFF.toString());
                    break;
                case USER:
                    req.login("USER","user1234");
                    req.getSession().setAttribute("type",UserType.USER.toString());
                    break;
            }
            req.getSession().setAttribute("id",user.getId());
        }catch (AuthenticationException e){
            log.log(LogType.ERROR,e.getMessage());
            resp.sendError(400,e.getMessage());
        }catch (UserNotFoundException e){
            log.log(LogType.ERROR,e.getMessage());
        }catch (Exception e){
            log.log(LogType.ERROR,e.getMessage());
        }
    }
}

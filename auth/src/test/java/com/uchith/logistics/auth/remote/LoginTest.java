package com.uchith.logistics.auth.remote;

import com.uchith.logistics.data.entity.User;
import jakarta.ejb.embeddable.EJBContainer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import javax.naming.Context;
import javax.naming.NamingException;
import java.util.HashMap;
import java.util.Map;

public class LoginTest{

    private Context context;
    private EJBContainer ejbContainer;

    @Test
    public void testLogin() throws NamingException {

        Map properties = new HashMap();
        properties.put(EJBContainer.PROVIDER,"./src/test/domain");

        ejbContainer = EJBContainer.createEJBContainer();
        context = ejbContainer.getContext();
        Login login = (Login) context.lookup("java:global/ear-1.0/com.uchith.logistics-auth-1.0/LoginImpl!com.uchith.logistics.auth.remote.Login");
        assertEquals(User.class,login.login("uchithvihanga@gmail.com","1234"));
        ejbContainer.close();

    }

}
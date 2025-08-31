package com.uchith.logistics.web.servlet;

import com.uchith.logistics.data.entity.Address;
import com.uchith.logistics.data.entity.Shipment;
import com.uchith.logistics.data.remote.ShipmentService;
import com.uchith.logistics.data.remote.UserService;
import com.uchith.logistics.web.dto.ShipmentDto;
import com.uchith.logistics.web.util.JsonConvert;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/shipment")
public class ShipmentServlet extends HttpServlet {

    @EJB(lookup = "com.uchith.logistics.data.remote.ShipmentService")
    private ShipmentService shipmentService;
    @EJB(lookup = "java:global/ear-1.0/com.uchith.logistics-logisticsData-1.0/UserServiceBean")
    private UserService userService;
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JsonConvert convert = new JsonConvert(req.getInputStream());
        ShipmentDto dto = (ShipmentDto) convert.convert(ShipmentDto.class);
        Shipment shipment = Shipment.builder()
                .from(Address.builder()
                        .line1(dto.getFromLine1())
                        .line2(dto.getToLine2())
                        .city(dto.getFromCity())
                        .state(dto.getFromState())
                        .country(dto.getFromCountry())
                        .build())
                .to(Address.builder()
                        .line1(dto.getToLine1())
                        .line2(dto.getToLine2())
                        .city(dto.getToCity())
                        .state(dto.getToState())
                        .country(dto.getToCountry())
                        .build())
                .currentPlace(dto.getCurrentPlace())
                .nextPlace(dto.getNextPlace())
                .user(userService.findById(Long.parseLong(req.getSession().getAttribute("id").toString())))
                .build();

        shipmentService.addShipment(shipment);
        resp.setStatus(200);
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        JsonConvert convert = new JsonConvert(req.getInputStream());
        ShipmentDto dto = (ShipmentDto) convert.convert(ShipmentDto.class);
        Shipment shipment = shipmentService.getById(dto.getId());
        shipment.setNextPlace(dto.getNextPlace());
        shipmentService.updateShipment(shipment);
        resp.setStatus(200);
    }
}

<%@ page import="java.util.*" %>
<%@ page import="jakarta.ejb.EJB" %>
<%@ page import="com.uchith.logistics.data.remote.ShipmentService" %>
<%@ page import="javax.naming.InitialContext" %>
<%@ page import="javax.naming.NamingException" %>
<%@ page import="com.uchith.logistics.data.entity.Shipment" %>
<%@ page import="com.uchith.logistics.data.exception.ShipmentNotFoundException" %><%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-10
  Time: 12:40
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>User Portal</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">
</head>
<body>
    <div class="container-fluid">
        <div class="row">
            <div class="col-12">
                <ul class="nav justify-content-end">
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown" href="#" role="button" aria-expanded="false">Profile</a>
                        <ul class="dropdown-menu">
                            <li><a class="dropdown-item" href="#">Update</a></li>
                            <li><hr class="dropdown-divider"></li>
                            <li><a class="dropdown-item" href="#">Logout</a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
        <div class="row">
            <div class="col-2 bg-dark">
                <div class="row gy-3 mt-4">
                    <div class="row gy-3 mt-4">
                        <jsp:include page="include/aside.jsp"/>
                    </div>
                </div>
            </div>
            <div class="col-10">
                <div class="row mt-4">
                    <div class="col-6">
                        <div class="row">
                            <%
                               try {
                                   ShipmentService service = (ShipmentService) new InitialContext().lookup("com.uchith.logistics.data.remote.ShipmentService");
                                   List<Shipment> shipments = service.getByUser(Long.parseLong(session.getAttribute("id").toString()));
                                   for(Shipment shipment : shipments){
                            %>
                            <div class="col-6">
                                <div class="card border-secondary mb-3">
                                    <div class="card-header bg-transparent border-success">
                                        <h4>Shipment Number</h4>
                                        <h6><%= shipment.getId()%></h6>
                                    </div>
                                    <div class="card-body text-success">
                                        <h4 class="text-dark"><i class="bi bi-arrow-up-circle-fill text-success"></i> <%= shipment.getTo().getLine1()%>,
                                            <%= shipment.getTo().getLine2()%>,
                                            <%= shipment.getTo().getCity()%>,
                                            <%= shipment.getTo().getState()%>,
                                            <%= shipment.getTo().getCountry()%>
                                        </h4>
                                        <hr/>
                                        <h4 class="text-dark"><i class="bi bi-arrow-down-circle-fill text-primary"></i> <%= shipment.getFrom().getLine1()%>,
                                            <%= shipment.getFrom().getLine2()%>,
                                            <%= shipment.getFrom().getCity()%>,
                                            <%= shipment.getFrom().getState()%>,
                                            <%= shipment.getFrom().getCountry()%>
                                        </h4>
                                    </div>
                                    <div class="card-footer bg-transparent border-success">Date: 2024-05-10</div>
                                </div>
                            </div>
                            <%
                                   }
                               } catch (NamingException e) {
                                   throw new RuntimeException(e);
                               } catch (ShipmentNotFoundException e){
                                    e.printStackTrace();
                               }
                            %>
                        </div>
                    </div>
                    <div class="col-6"></div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>

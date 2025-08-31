<%@ page import="javax.naming.NamingException" %>
<%@ page import="com.uchith.logistics.data.remote.ShipmentService" %>
<%@ page import="javax.naming.InitialContext" %>
<%@ page import="com.uchith.logistics.data.entity.Shipment" %>
<%@ page import="java.util.List" %><%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-11
  Time: 16:05
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>All Shipments</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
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
        <div class="col-10 offset-1">
            <table class="table">
                <thead>
                <tr>
                    <th scope="col">ID</th>
                    <th scope="col">User Name</th>
                    <th scope="col">Destination</th>
                    <th scope="col">Action</th>
                </tr>
                </thead>
                <tbody class="table-group-divider">
                <%
                    try {
                        ShipmentService service = (ShipmentService) new InitialContext().lookup("com.uchith.logistics.data.remote.ShipmentService");
                        List<Shipment> shipments = service.getByUser(Long.parseLong(session.getAttribute("id").toString()));
                        for (Shipment shipment : shipments){
                %>
                <tr>
                    <th scope="row"><%=shipment.getId()%></th>
                    <td><%=shipment.getUser().getFirstName()+" "+shipment.getUser().getLastName()%></td>
                    <td><%= shipment.getTo().getLine1()%>,
                        <%= shipment.getTo().getLine2()%>,
                        <%= shipment.getTo().getCity()%>,
                        <%= shipment.getTo().getState()%>,
                        <%= shipment.getTo().getCountry()%></td>
                    <td><a class="btn btn-sm btn-primary" href="../admin/update-shipment.jsp?id=<%=shipment.getId()%>">Update</a></td>
                </tr>
                <%
                        }
                    }catch (NamingException e){
                        e.printStackTrace();
                    }
                %>

                </tbody>
            </table>
        </div>
    </div>
</div>
</body>
</html>

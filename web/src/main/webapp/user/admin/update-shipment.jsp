<%@ page import="com.uchith.logistics.data.remote.ShipmentService" %>
<%@ page import="javax.naming.InitialContext" %>
<%@ page import="javax.naming.NamingException" %>
<%@ page import="com.uchith.logistics.data.entity.Shipment" %>
<%@ page import="com.uchith.logistics.data.exception.ShipmentNotFoundException" %><%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-11
  Time: 19:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Update Shipments</title>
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
            <div class="col-2 bg-dark">
                <div class="row gy-3 mt-4">
                    <jsp:include page="../include/aside.jsp"/>
                </div>
            </div>
            <div class="col-10">
                <%
                    try {
                        Long id = Long.parseLong(request.getParameter("id"));
                        ShipmentService service = (ShipmentService) new InitialContext().lookup("com.uchith.logistics.data.remote.ShipmentService");
                        Shipment shipment = service.getById(id);
                        %>
                <div class="row">
                    <div class="col-2">User Name:</div>
                    <div class="col-10"><%=shipment.getUser().getFirstName()+" "+shipment.getUser().getLastName()%></div>
                </div>
                <div class="row">
                    <div class="col-2">From:</div>
                    <div class="col-10"><%=shipment.getFrom().getLine1()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getFrom().getLine2()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getFrom().getCity()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getFrom().getState()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getFrom().getCountry()%>.</div>

                </div>
                <div class="row">
                    <div class="col-2">To:</div>
                    <div class="col-10"><%=shipment.getTo().getLine1()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getTo().getLine2()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getTo().getCity()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getTo().getState()%>,</div>
                    <div class="col-10 offset-2"><%=shipment.getTo().getCountry()%>.</div>
                </div>
                <div class="row">
                    <div class="col-10">
                        <div class="mb-3">
                            <label for="next-place" class="form-label">Next Place</label>
                            <input type="email" class="form-control" id="next-place">
                        </div>
                    </div>
                </div>
                <div class="row">
                    <div class="col-2 offset-8 d-grid">
                        <button class="btn bnt-primary" id="update-btn">Update</button>
                    </div>
                </div>
                <%
                    } catch (NamingException e) {
                        e.printStackTrace();
                    }catch (ShipmentNotFoundException e){
                        e.printStackTrace();
                    }

                %>

            </div>
        </div>
    </div>
<script>
    document.getElementById('update-btn').addEventListener('click',()=>{
        let nextPlace = document.getElementById('next-place');
        fetch('/web/shipment',{
            method:'put',
            body:JSON.stringify({
                "id":<%=request.getParameter("id")%>,
                "nextPlace":nextPlace.value,
            })
        }).then(response=>{
            response.ok?
                location.reload():
                alert('Please Try again later...!');
        })
    })
</script>
</body>
</html>

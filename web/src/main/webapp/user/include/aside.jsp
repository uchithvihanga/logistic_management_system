<%@ page import="java.util.Map" %>
<%@ page import="java.util.LinkedHashMap" %>
<%@ page import="java.util.Iterator" %><%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-20
  Time: 10:11
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Map<String, String> map = new LinkedHashMap<>();
    map.put("Dashboard","user/user-portal.jsp");
    try{
        String userType = request.getSession().getAttribute("type").toString();
        switch (userType){
            case "STAFF":
                map.put("Add Shipment","user/staff/add-shipment.jsp");
                map.put("View Shipments","user/staff/view-shipments.jsp");
                map.put("Add User","auth/register.jsp");
                break;
            case "ADMIN":
                map.put("Add Shipment","user/staff/add-shipment.jsp");
                map.put("View Shipments","user/staff/view-shipments.jsp");
                map.put("Add User","auth/register.jsp");
                break;
        }
    }catch (NullPointerException e){
        response.sendRedirect("/web/auth/login.jsp");
    }
%>
<%
    Iterator<String> iterator = map.keySet().iterator();
    while (iterator.hasNext()){
        String tag = iterator.next();
        String path = map.get(tag);
%>
<div class="col-12">
    <a class="fw-bold fs-5 text-light text-decoration-none" href="/web/<%=path%>"><%=tag%></a>
</div>
<%
    }
%>

<div class="col-12">
    <label class="fw-bold fs-5 text-light" id="logout">Logout</label>
</div>

<script>
    document.getElementById('logout').addEventListener('click',()=>{
        fetch('/web/logout',{
            method:'get',
        }).then(response => {
            response.status == 302?
                window.location = '/web/auth/login.jsp':
                console.log('logout unsuccessful')
        })
    })
</script>

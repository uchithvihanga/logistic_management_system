<%@ page import="java.util.List" %>
<%@ page import="java.util.ArrayList" %>
<%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-08
  Time: 10:58
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    try{
        String userType = request.getSession().getAttribute("type").toString();
        if(userType.equals("USER"))
            response.sendError(401);
    }catch (NullPointerException e){
        response.sendRedirect("/web/auth/login.jsp");
    }
%>
<html>
<head>
    <title>Register</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
<div class="container-fluid">
    <div class="row mt-5">
        <div class="col-12 mt-5 text-center">
            <label class="fs-1 fw-bold">Register</label>
        </div>
        <div class="col-4 offset-4 border border-1 border-secondary bg-light rounded">
            <div class="row my-5 px-2">
                <div class="mb-3">
                    <label class="form-label">First Name</label>
                    <input type="text" id="fn" class="form-control">
                </div>
                <div class="mb-3">
                    <label class="form-label">Last Name</label>
                    <input type="text" id="ln" class="form-control">
                </div>
                <div class="mb-3">
                    <label class="form-label">Email</label>
                    <input type="email" id="email" class="form-control" placeholder="name@example.com">
                </div>
                <div class="mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" id="password" class="form-control">
                </div>

                <%
                    List<String> list = new ArrayList<>();
                    try {
                        String type = request.getSession().getAttribute("type").toString();

                        if (type.equals("ADMIN")) {
                            list.add("Admin");
                            list.add("Staff");
                            list.add("User");
                        } else if (type.equals("STAFF")) {
                            list.add("User");
                        }
                    }catch (NullPointerException e){
                        response.sendRedirect("/web/auth/login.jsp");
                    }
                %>


                <div class="mb-3">
                    <label class="form-label">User Type</label>
                    <select class="form-select">
                        <option value="none">Select a User Type</option>
                        <%
                            for(String item : list){
                        %>
                        <option value="<%=item%>"><%=item%></option>
                        <%
                        }
                        %>
                    </select>
                </div>
                <div class="col-4 mt-4 offset-4 d-grid">
                    <button class="btn btn-sm btn-primary" id="register-btn">Register</button>
                </div>
            </div>
        </div>
    </div>
</div>
<script>
    document.getElementById('register-btn').addEventListener('click',()=>{
        let firstName = document.getElementById('fn').value;
        let lastName = document.getElementById('ln').value;
        let email = document.getElementById('email').value;
        let password = document.getElementById('password').value;

        fetch('/web/register',{
            method:'post',
            body:JSON.stringify({
                "firstName": firstName,
                "lastName":lastName,
                "email":email,
                "password":password,
            }),
        }).then(response =>response.text())
            .then(text =>{
                console.log(text);
            })
    });
</script>
</body>
</html>

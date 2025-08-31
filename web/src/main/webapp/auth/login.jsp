<%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-08
  Time: 10:58
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Login</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.2.3/dist/css/bootstrap.min.css" rel="stylesheet"/>
</head>
<body>
    <div class="container-fluid">
        <div class="row mt-5">
            <div class="col-12 mt-5 text-center">
                <label class="fs-1 fw-bold">Login</label>
            </div>
            <div class="col-4 offset-4 border border-1 border-secondary bg-light rounded">
                <div class="row my-5 px-2">
                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" id="email" class="form-control" placeholder="name@example.com">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Password</label>
                        <input type="password" id="password" class="form-control">
                    </div>
                    <div class="col-4 mt-4 offset-4 d-grid">
                        <button class="btn btn-sm btn-primary" id="login-btn">Login</button>
                    </div>
                </div>
            </div>
        </div>
    </div>
<script>
    document.getElementById('login-btn').addEventListener('click',()=>{

        let email = document.getElementById('email').value;
        let password = document.getElementById('password').value;

        fetch('/web/login',{
            method:'post',
            body:JSON.stringify({
                "email": email,
                "password":password,
            })
        }).then(async response => {
            if(response.status == 200){
                window.location = '/web/user/user-portal.jsp';
            }else {
                alert("Invalid email or password...!")
            }
        })
    });
</script>
</body>
</html>

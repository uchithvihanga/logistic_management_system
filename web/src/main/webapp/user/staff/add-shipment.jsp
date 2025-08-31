<%--
  Created by IntelliJ IDEA.
  User: uchithvihanga
  Date: 2024-05-08
  Time: 23:11
  To change this template use File | Settings | File Templates.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>


<html>
<head>
    <title>Add a Shipment</title>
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
                <div class="row">
                    <div class="col-8 offset-2">
                        <div class="row gx-2">
                            <div class="col-6 px-3 py-2 rounded bg-light">
                                <div class="row">
                                    <div class="col-12 my-2">
                                        <label class="fs-3 fw-bold">From:</label>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad1-from-ad-line1" class="form-label">Line 1</label>
                                            <input type="email" class="form-control" id="ad1-from-ad-line1">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad1-from-ad-line2" class="form-label">Line 2</label>
                                            <input type="email" class="form-control" id="ad1-from-ad-line2">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad1-city" class="form-label">City</label>
                                            <input type="email" class="form-control" id="ad1-city">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad1-state" class="form-label">State</label>
                                            <input type="email" class="form-control" id="ad1-state">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad1-country" class="form-label">Country</label>
                                            <input type="email" class="form-control" id="ad1-country">
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-6 px-3 py-2 rounded bg-light">
                                <div class="row">
                                    <div class="col-12 my-2">
                                        <label class="fs-3 fw-bold">To:</label>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad2-from-ad-line1" class="form-label">Line 1</label>
                                            <input type="email" class="form-control" id="ad2-from-ad-line1">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad2-from-ad-line2" class="form-label">Line 2</label>
                                            <input type="email" class="form-control" id="ad2-from-ad-line2">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad2-city" class="form-label">City</label>
                                            <input type="email" class="form-control" id="ad2-city">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad2-state" class="form-label">State</label>
                                            <input type="email" class="form-control" id="ad2-state">
                                        </div>
                                    </div>
                                    <div class="col-12">
                                        <div class="mb-3">
                                            <label for="ad2-country" class="form-label">Country</label>
                                            <input type="email" class="form-control" id="ad2-country">
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="col-6 mt-3">
                                <div class="mb-3">
                                    <label for="current-place" class="form-label">Current Place</label>
                                    <input type="email" class="form-control" id="current-place">
                                </div>
                            </div>
                            <div class="col-6 mt-3">
                                <div class="mb-3">
                                    <label for="next-place" class="form-label">Next Place</label>
                                    <input type="email" class="form-control" id="next-place">
                                </div>
                            </div>
                            <div class="col-2 offset-10 d-grid">
                                <button class="btn btn-primary" id="save-btn">Save</button>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>

<script>
    document.getElementById('save-btn').addEventListener('click',()=>{
       let fromLine1 = document.getElementById('ad1-from-ad-line1');
        let fromLine2 = document.getElementById('ad1-from-ad-line2');
        let fromCity = document.getElementById('ad1-city');
        let fromState = document.getElementById('ad1-state');
        let fromCountry = document.getElementById('ad1-country');
        let toLine1 = document.getElementById('ad2-from-ad-line1');
        let toLine2 = document.getElementById('ad2-from-ad-line2');
        let toCity = document.getElementById('ad2-city');
        let toState = document.getElementById('ad2-state');
        let toCountry = document.getElementById('ad2-country');
        let currentPlace = document.getElementById('ad2-country');
        let nextPlace = document.getElementById('ad2-country');

        fetch('/web/shipment',{
            method:'post',
            body:JSON.stringify({
                "fromLine1":fromLine1.value,
                "fromLine2":fromLine2.value,
                "fromCity":fromCity.value,
                "fromState":fromState.value,
                "fromCountry":fromCountry.value,
                "toLine1":toLine1.value,
                "toLine2":toLine2.value,
                "toCity":toCity.value,
                "toState":toState.value,
                "toCountry":toCountry.value,
                "currentPlace":currentPlace.value,
                "nextPlace":nextPlace.value
            })
        }).then(response => {
            response.ok?
                location.reload():
                alert('Please Try again later...!');
        })

    });
</script>

</body>
</html>

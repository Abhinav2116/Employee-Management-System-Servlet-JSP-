<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Dashboard</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<jsp:include page="header.jsp"/>

<div class="container mt-4">

    <h2 class="mb-4">Dashboard</h2>

    <!-- CARDS -->
    <div class="row">

        <!-- Total Employees -->
        <div class="col-md-4">
            <div class="card text-white bg-primary mb-3 shadow">
                <div class="card-body text-center">
                    <h5 class="card-title">Total Employees</h5>
                    <h2>${totalEmployees}</h2>
                </div>
            </div>
        </div>

        <!-- Add Employee -->
        <div class="col-md-4">
            <div class="card text-white bg-success mb-3 shadow">
                <div class="card-body text-center">
                    <h5 class="card-title">Add Employee</h5>
                    <a href="add-employee" class="btn btn-light mt-2">Add</a>
                </div>
            </div>
        </div>

        <!-- View Employees -->
        <div class="col-md-4">
            <div class="card text-white bg-warning mb-3 shadow">
                <div class="card-body text-center">
                    <h5 class="card-title">View Employees</h5>
                    <a href="employees" class="btn btn-dark mt-2">View</a>
                </div>
            </div>
        </div>

    </div>

</div>

<jsp:include page="footer.jsp"/>

</body>
</html>
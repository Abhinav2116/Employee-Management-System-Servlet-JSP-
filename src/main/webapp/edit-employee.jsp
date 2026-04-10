<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Edit Employee</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Edit Employee</h2>
    
    <!-- Error Message -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>
    
    <!-- Success Message -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <form action="updateEmployee" method="post" enctype="multipart/form-data">
        <!-- FIXED: Consistent parameter name -->
        <input type="hidden" name="id" value="${employee.id}"/>

        <div class="mb-3">
            <label class="form-label">Name *</label>
            <input type="text" name="name" class="form-control" value="${employee.name}" required>
        </div>
        
        <div class="mb-3">
            <label class="form-label">Email *</label>
            <input type="email" name="email" class="form-control" value="${employee.email}" required>
        </div>
        
        <div class="mb-3">
            <label class="form-label">Department *</label>
            <input type="text" name="department" class="form-control" value="${employee.department}" required>
        </div>
        
        <div class="mb-3">
            <label class="form-label">Salary *</label>
            <input type="number" name="salary" class="form-control" value="${employee.salary}" step="0.01" required>
        </div>
        
        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" name="phone" class="form-control" value="${employee.phone}">
        </div>
        
        <div class="mb-3">
            <label class="form-label">Photo</label>
            <input type="file" name="photo" class="form-control" accept="image/*">
            <c:if test="${not empty employee.photo}">
                <div class="mt-2">
                    <img src="uploads/${employee.photo}" width="80" class="img-thumbnail"/>
                    <br>
                    <small>Current photo: ${employee.photo}</small>
                </div>
            </c:if>
        </div>

        <button type="submit" class="btn btn-success">Update Employee</button>
        <a href="employees" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
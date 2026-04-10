<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:include page="header.jsp"/>
<html>
<head>
    <title>Add Employee</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
</head>
<body>
<div class="container mt-5">
    <h2>Add Employee</h2>

    <!-- Error Message -->
    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <!-- Success Message -->
    <c:if test="${not empty message}">
        <div class="alert alert-success">${message}</div>
    </c:if>

    <form action="add-employee" method="post" enctype="multipart/form-data" class="shadow p-4 rounded bg-light">
        
        <div class="mb-3">
            <label class="form-label">Name *</label>
            <input type="text" class="form-control" name="name" placeholder="Enter full name" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Email *</label>
            <input type="email" class="form-control" name="email" placeholder="Enter email address" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Department</label>
            <input type="text" class="form-control" name="department" placeholder="Enter department">
        </div>

        <div class="mb-3">
            <label class="form-label">Salary *</label>
            <input type="number" class="form-control" name="salary" step="0.01" placeholder="Enter salary" required>
        </div>

        <div class="mb-3">
            <label class="form-label">Phone</label>
            <input type="text" class="form-control" name="phone" placeholder="Enter phone number">
        </div>

        <div class="mb-3">
            <label class="form-label">Photo</label>
            <input type="file" class="form-control" name="photo" accept="image/*">
        </div>

        <button type="submit" class="btn btn-success">Add Employee</button>
        <a href="employees" class="btn btn-secondary">Cancel</a>
    </form>
</div>
</body>
</html>
<jsp:include page="footer.jsp"/>

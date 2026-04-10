<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!-- SESSION CHECK -->
<c:if test="${empty sessionScope.username}">
    <c:redirect url="login.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <title>Employee List</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body>

<!-- HEADER -->
<jsp:include page="header.jsp"/>

<!-- MAIN CONTENT -->
<div class="container mt-4">

    <h2 class="mb-3">Employee List</h2>

    <!-- SEARCH -->
    <form method="get" action="employees" class="row g-2 mb-3">
        <div class="col-md-4">
            <input type="text" name="search" class="form-control"
                   placeholder="Search by name or department"
                   value="${search}">
        </div>
        <div class="col-auto">
            <button type="submit" class="btn btn-primary">Search</button>
        </div>
    </form>

    <!-- TABLE -->
    <div class="table-responsive">
        <table class="table table-striped table-bordered text-center align-middle">

            <thead class="table-dark">
                <tr>
                    <th>ID</th>

                    <th>
                        <a class="text-white text-decoration-none"
                           href="employees?sortField=name&sortDir=${sortDir eq 'asc' ? 'desc' : 'asc'}">
                           Name
                        </a>
                    </th>

                    <th>Email</th>

                    <th>
                        <a class="text-white text-decoration-none"
                           href="employees?sortField=salary&sortDir=${sortDir eq 'asc' ? 'desc' : 'asc'}">
                           Salary
                        </a>
                    </th>

                    <th>Department</th>
                    <th>Phone</th>
                    <th>Photo</th>
                    <th>Action</th>
                </tr>
            </thead>

            <tbody>
                <c:forEach var="employee" items="${employees}">
                    <tr>
                        <td>${employee.id}</td>

                        <td><c:out value="${employee.name}"/></td>
                        <td><c:out value="${employee.email}"/></td>
                        <td>${employee.salary}</td>
                        <td><c:out value="${employee.department}"/></td>
                        <td><c:out value="${employee.phone}"/></td>

                        <td>
                            <c:if test="${not empty employee.photo}">
                                <img src="uploads/${employee.photo}" width="50" class="rounded">
                            </c:if>
                        </td>

                        <td>
                            <!-- EDIT -->
                            <a href="editEmployee?id=${employee.id}" 
                               class="btn btn-primary btn-sm">
                                Edit
                            </a>

                            <!-- DELETE -->
                            <form action="delete-employee" method="post" style="display:inline;">
                                <input type="hidden" name="id" value="${employee.id}">
                                <button type="submit"
                                        class="btn btn-danger btn-sm"
                                        onclick="return confirm('Are you sure?')">
                                    Delete
                                </button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>

        </table>
    </div>

    <!-- PAGINATION -->
    <nav>
        <ul class="pagination justify-content-center">
            <c:forEach var="i" begin="1" end="${totalPages}">
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link"
                       href="employees?page=${i}&search=${search}&sortField=${sortField}&sortDir=${sortDir}">
                        ${i}
                    </a>
                </li>
            </c:forEach>
        </ul>
    </nav>

</div>

<!-- FOOTER -->
<jsp:include page="footer.jsp"/>

</body>
</html>
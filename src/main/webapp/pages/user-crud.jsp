<%--
  Created by IntelliJ IDEA.
  User: hello soncute nka
  Date: 8/2/2025
  Time: 10:50 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!doctype html>
<html lang="en">
<head>
  <meta charset="utf-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>User Management</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
  <nav class="mb-4">
    <a href="${pageContext.request.contextPath}/home">Home</a> |
    <a href="${pageContext.request.contextPath}/admin/videos">Video Management</a>
  </nav>

  <h2 class="mb-4">User Management</h2>

  <c:if test="${not empty message}">
    <div class="alert alert-info">${message}</div>
  </c:if>

  <%-- Form nhập liệu --%>
  <form method="post">
    <div class="row">
      <div class="col-md-6">
        <div class="form-group mb-3">
          <label for="id">Username</label>
          <input type="text" class="form-control" id="id" name="id" value="${form.id}" <c:if test="${not empty form.id}">readonly</c:if>>
        </div>
        <div class="form-group mb-3">
          <label for="fullname">Fullname</label>
          <input type="text" class="form-control" id="fullname" name="fullname" value="${form.fullname}">
        </div>
        <div class="form-group mb-3">
          <label>Role</label><br>
          <div class="form-check form-check-inline">
            <input class="form-check-input" type="radio" name="admin" id="adminRole" value="true" ${form.admin ? 'checked' : ''}>
            <label class="form-check-label" for="adminRole">Admin</label>
          </div>
          <div class="form-check form-check-inline">
            <input class="form-check-input" type="radio" name="admin" id="userRole" value="false" ${!form.admin ? 'checked' : ''}>
            <label class="form-check-label" for="userRole">User</label>
          </div>
        </div>
      </div>
      <div class="col-md-6">
        <div class="form-group mb-3">
          <label for="password">Password</label>
          <input type="password" class="form-control" id="password" name="password" value="${form.password}">
        </div>
        <div class="form-group mb-3">
          <label for="email">Email Address</label>
          <input type="email" class="form-control" id="email" name="email" value="${form.email}">
        </div>
      </div>
    </div>

    <div class="mt-3">
      <button class="btn btn-primary" formaction="${pageContext.request.contextPath}/admin/users/create">Create</button>
      <button class="btn btn-success" formaction="${pageContext.request.contextPath}/admin/users/update">Update</button>
      <button class="btn btn-danger" formaction="${pageContext.request.contextPath}/admin/users/delete">Delete</button>
      <a class="btn btn-secondary" href="${pageContext.request.contextPath}/admin/users/reset">Reset</a>
    </div>
  </form>

  <hr>

  <%-- Bảng hiển thị danh sách --%>
  <h3>User List</h3>
  <table class="table table-bordered table-striped">
    <thead class="table-dark">
    <tr>
      <th>Username</th>
      <th>Fullname</th>
      <th>Email</th>
      <th>Role</th>
      <th>Actions</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="u" items="${users}">
      <tr>
        <td>${u.id}</td>
        <td>${u.fullname}</td>
        <td>${u.email}</td>
        <td>${u.admin ? 'Admin' : 'User'}</td>
        <td>
          <a href="${pageContext.request.contextPath}/admin/users/edit/${u.id}" class="btn btn-sm btn-warning">Edit</a>
        </td>
      </tr>
    </c:forEach>
    </tbody>
  </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
<%--
  Created by IntelliJ IDEA.
  User: hello soncute nka
  Date: 8/3/2025
  Time: 1:49 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head><title>Video Management</title></head>
<body>
<h2>Video Management</h2>
<c:if test="${not empty message}"><p style="color: blue;">${message}</p></c:if>
<form method="post">
  <p>YouTube ID: <input name="id" value="${form.id}" <c:if test="${not empty form.id}">readonly</c:if>></p>
  <p>Title: <input name="title" value="${form.title}"></p>
  <p>Description: <input name="description" value="${form.description}"></p>
  <p>Active? <input type="radio" name="active" value="true" ${form.active ? 'checked':''}> Yes
    <input type="radio" name="active" value="false" ${!form.active ? 'checked':''}> No</p>
  <button formaction="${pageContext.request.contextPath}/admin/videos/create">Create</button>
  <button formaction="${pageContext.request.contextPath}/admin/videos/update">Update</button>
  <button formaction="${pageContext.request.contextPath}/admin/videos/delete">Delete</button>
  <a href="${pageContext.request.contextPath}/admin/videos/reset">Reset</a>
</form>
<hr>
<table border="1" cellpadding="5">
  <tr><th>ID</th><th>Title</th><th>Active</th><th>Actions</th></tr>
  <c:forEach var="v" items="${videos}">
    <tr>
      <td>${v.id}</td>
      <td>${v.title}</td>
      <td>${v.active}</td>
      <td><a href="${pageContext.request.contextPath}/admin/videos/edit/${v.id}">Edit</a></td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
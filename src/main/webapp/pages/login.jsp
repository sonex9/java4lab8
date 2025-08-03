<%--
  Created by IntelliJ IDEA.
  User: hello soncute nka
  Date: 8/3/2025
  Time: 12:43 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
  <title>Login</title>
</head>
<body>
<h2>Login</h2>

<%-- Hiển thị thông báo lỗi nếu có --%>
<c:if test="${not empty message}">
  <p style="color: red;">${message}</p>
</c:if>

<%-- Form đăng nhập gửi dữ liệu đến LoginServlet --%>
<form action="${pageContext.request.contextPath}/login" method="post">
  <p>Username: <input name="id"></p>
  <p>Password: <input name="password" type="password"></p>
  <button type="submit">Login</button>
</form>
</body>
</html>
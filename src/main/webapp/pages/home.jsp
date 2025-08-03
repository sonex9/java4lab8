<%--
  Created by IntelliJ IDEA.
  User: hello soncute nka
  Date: 8/3/2025
  Time: 1:47 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head><title>Home Page</title></head>
<body>
<h1>Video Entertainment</h1>
<%-- HIỂN THỊ BỘ ĐẾM --%>
<p><b>Visitors: ${applicationScope.visitors}</b></p>
<hr>
<div style="text-align: right">
    <c:choose>
        <c:when test="${empty sessionScope.user}">
            <a href="${pageContext.request.contextPath}/login">Login</a>
        </c:when>
        <c:otherwise>
            Hello, <b>${sessionScope.user.fullname}</b>
            <a href="${pageContext.request.contextPath}/logout">Logout</a>
            <c:if test="${sessionScope.user.admin}">
                | <a href="${pageContext.request.contextPath}/admin/users">User Management</a>
                | <a href="${pageContext.request.contextPath}/admin/videos">Video Management</a>
            </c:if>
        </c:otherwise>
    </c:choose>
</div>
<h3>Video List</h3>
<div style="display: grid; grid-template-columns: repeat(3, 1fr); gap: 20px;">
    <c:forEach var="video" items="${videos}">
        <div>
            <h4>${video.title}</h4>
            <iframe width="100%" height="200"
                    src="https://www.youtube.com/embed/${video.id}"
                    title="YouTube video player" frameborder="0" allowfullscreen>
            </iframe>
        </div>
    </c:forEach>
</div>
</body>
</html>
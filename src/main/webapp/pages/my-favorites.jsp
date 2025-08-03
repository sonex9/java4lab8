<%--
  Created by IntelliJ IDEA.
  User: hello soncute nka
  Date: 8/3/2025
  Time: 12:21 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
  <title>My Favorites</title>
</head>
<body>
<h1>${user.fullname}</h1>
<h3>Các video đã yêu thích:</h3>
<ul>
  <c:forEach var="fav" items="${user.favorites}">
    <li>${fav.video.title}</li>
  </c:forEach>
</ul>
</body>
</html>
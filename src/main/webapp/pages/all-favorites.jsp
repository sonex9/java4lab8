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
  <title>All Favorites</title>
</head>
<body>
<h1>All Favorite Videos</h1>
<table border="1" cellpadding="5" cellspacing="0">
  <thead>
  <tr>
    <th>Video Title</th>
    <th>Liked By</th>
    <th>Liked Date</th>
  </tr>
  </thead>
  <tbody>
  <c:forEach var="fav" items="${favorites}">
    <tr>
      <td>${fav.video.title}</td>
      <td>${fav.user.fullname}</td>
      <td>${fav.likeDate}</td>
    </tr>
  </c:forEach>
  </tbody>
</table>
</body>
</html>
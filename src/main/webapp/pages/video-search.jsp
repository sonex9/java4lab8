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
<head><title>Video Search</title></head>
<body>
<h2>Search Video by Title</h2>
<form action="${pageContext.request.contextPath}/search" method="get">
  Keyword: <input name="keyword" value="${param.keyword}">
  <button>Search</button>
</form>
<hr>
<c:if test="${not empty videos}">
  <table border="1" cellpadding="5">
    <tr><th>Title</th><th>Likes</th><th>Active</th></tr>
    <c:forEach var="v" items="${videos}">
      <tr>
        <td>${v.title}</td>
        <td>${v.favorites.size()}</td>
        <td>${v.active}</td>
      </tr>
    </c:forEach>
  </table>
</c:if>
</body>
</html>
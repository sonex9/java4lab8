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
<head><title>Share Report</title></head>
<body>
<h2>Share Report by Video</h2>
<table border="1" cellpadding="5">
  <tr>
    <th>Video Title</th>
    <th>Share Count</th>
    <th>First Shared</th>
    <th>Last Shared</th>
  </tr>
  <c:forEach var="r" items="${reports}">
    <tr>
      <td>${r.group}</td>
      <td>${r.count}</td>
      <td>${r.min}</td>
      <td>${r.max}</td>
    </tr>
  </c:forEach>
</table>
</body>
</html>
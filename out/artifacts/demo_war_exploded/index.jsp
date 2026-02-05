<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2025/11/06
  Time: 20:26
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
  <head>
    <title>$Title$</title>
  </head>
  <body>
    <h1>こんにちは!${userName}</h1>
    <a href="<%=path%>/logoutServlet">退出</a>
    <br><br>
    <c:forEach items="${menus}" var="m">
      <c:if test="${m.checkId != null}">
        <a href="<%=path%>${m.menuPath}">${m.menuName}</a>
      </c:if>
    </c:forEach>
<%--    <a href="<%=path%>/userServlet?type=0">ユーザー管理</a>--%>
<%--    <a href="<%=path%>/roleServlet?type=0">役割管理</a>--%>
<%--    <a href="<%=path%>/menuServlet?type=0">メニュー管理</a>--%>
<%--    <a href="<%=path%>/roleMenuServlet?type=0">権限管理</a>--%>
    <hr/>
    <br/>
  </body>
</html>

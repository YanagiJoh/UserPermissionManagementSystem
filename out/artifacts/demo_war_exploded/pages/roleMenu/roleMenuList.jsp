<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2026/01/24
  Time: 22:02
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>役割リスト</title>
</head>
<body>
<jsp:include page="/index.jsp"/>
<form method="post" id="queryForm" action="<%=path%>/roleMenuServlet">
    <input type="text" name="rName" value="${role.roleName}" placeholder="役割名称"/>
    <input type="hidden" name="type" value="0"/>
    <input type="hidden" name="pageNum" value="${pageNum}"/>
    <input type="hidden" id="changeNum" name="changeNum" value=""/>
    <button onclick="changePage(0)">クエリ</button>
</form>
<table border="1">
    <tr>
        <td>項番</td>
        <td>役割名称</td>
        <td>操作</td>
    </tr>
    <c:forEach items="${roleList}" var="l" varStatus="vs">
        <tr>
            <td>${vs.index + 1}</td>
            <td>${l.roleName}</td>
            <td>
                <button type="button" onclick="editRoleMenu(${l.roleId})">権限編集</button>
            </td>
        </tr>
    </c:forEach>
</table>
<button onclick="changePage(-1)">前のページ</button>
<button onclick="changePage(1)">次のページ</button>
今 ${pageNum} ページ目，合計 ${totalPageNum} ページ，合計 ${totalNum} 件
</body>
</html>

<script>
    function changePage(num) {
        document.getElementById("changeNum").value = num;
        document.getElementById("queryForm").submit();
    }

    function editRoleMenu(roleId) {
        window.location.href = "<%=path%>/roleMenuServlet?type=1&roleId=" + roleId;
    }
</script>

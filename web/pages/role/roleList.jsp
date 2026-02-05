<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2026/01/02
  Time: 18:26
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
<jsp:include page="/index.jsp" />
<button type="button" onclick="addRole()">追加</button>
<form method="post" id="queryForm" action="<%=path%>/roleServlet">
    <input type="text" name="rName" value="${role.roleName}" placeholder="役割名称" />
    <input type="hidden" name="type" value="0" />
    <input type="hidden" name="pageNum" value="${pageNum}" />
    <input type="hidden" id="changeNum" name="changeNum" value="" />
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
                <button type="button" onclick="editRole('${l.roleId}')">編集</button>
                <button type="button" onclick="deleteRole('${l.roleId}')">削除</button>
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
    function changePage(num){
        document.getElementById("changeNum").value = num;
        document.getElementById("queryForm").submit();
    }
    function addRole() {
        window.location.href = "<%=path%>/pages/role/addRole.jsp";
    }

    function editRole(roleId) {
        window.location.href = "<%=path%>/roleServlet?type=2&roleId=" + roleId;
    }

    function deleteRole(roleId) {
        if(window.confirm("本当に削除してもよろしいでしょうか？")){
            window.location.href = "<%=path%>/roleServlet?type=3&roleId=" + roleId;
        }
    }
</script>

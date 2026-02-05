<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2025/11/16
  Time: 15:53
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ユーザー管理</title>
</head>
<body>
<jsp:include page="/index.jsp" />
<button type="button" onclick="addUser()">追加</button>
<form method="post" id="queryForm" action="<%=path%>/userServlet">
    <input type="text" name="uId" value="${user.userId}" placeholder="ユーザID" />
    <input type="text" name="uName" value="${user.userName}" placeholder="名前" />
    <select name="gdr">
        <option value="0">性別</option>
        <option value="1" <c:if test="${user.gender == 1}">selected</c:if>>男</option>
        <option value="2" <c:if test="${user.gender == 2}">selected</c:if>>女</option>
    </select>
    <input type="hidden" name="type" value="0" />
    <input type="hidden" name="pageNum" value="${pageNum}" />
    <input type="hidden" id="changeNum" name="changeNum" value="" />
    <button onclick="changePage(0)">クエリ</button>
</form>
<table border="1">
    <tr>
        <td>項番</td>
        <td>ユーザーID</td>
        <td>名前</td>
        <td>性別</td>
        <td>役割</td>
        <td>操作</td>
    </tr>
    <c:forEach items="${userList}" var="l" varStatus="vs">
        <tr>
            <td>${vs.index + 1}</td>
            <td>${l.userId}</td>
            <td>${l.userName}</td>
            <td>${l.gender == 1 ? '男': '女'}</td>
            <td>${l.roleName}</td>
            <td>
                <button type="button" onclick="editUser('${l.userId}')">編集</button>
                <button type="button" onclick="deleteUser('${l.userId}')">削除</button>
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
    function addUser() {
        window.location.href = "<%=path%>/userServlet?type=2";
    }

    function editUser(userId) {
        window.location.href = "<%=path%>/userServlet?type=2&userId=" + userId;
    }

    function deleteUser(userId) {
        if(window.confirm("本当に削除してもよろしいでしょうか？")){
            window.location.href = "<%=path%>/userServlet?type=3&userId=" + userId;
        }
    }
</script>

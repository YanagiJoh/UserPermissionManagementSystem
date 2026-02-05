<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2026/01/24
  Time: 20:59
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<jsp:include page="/index.jsp"/>
<button type="button" onclick="addMenu()">追加</button>
<form method="post" id="queryForm" action="<%=path%>/menuServlet">
    <input type="text" name="mName" value="${menu.menuName}" placeholder="メニュー名称"/>
    <input type="hidden" name="type" value="0"/>
    <input type="hidden" name="pageNum" value="${pageNum}"/>
    <input type="hidden" id="changeNum" name="changeNum" value=""/>
    <button onclick="changePage(0)">クエリ</button>
</form>
<table border="1">
    <tr>
        <td>項番</td>
        <td>メニュー名称</td>
        <td>メニューパス</td>
        <td>操作</td>
    </tr>
    <c:forEach items="${menuList}" var="l" varStatus="vs">
        <tr>
            <td>${vs.index + 1}</td>
            <td>${l.menuName}</td>
            <td>${l.menuPath}</td>
            <td>
                <button type="button" onclick="editMenu('${l.menuId}')">編集</button>
                <button type="button" onclick="deleteMenu('${l.menuId}')">削除</button>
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

    function addMenu() {
        window.location.href = "<%=path%>/pages/menu/addMenu.jsp";
    }

    function editMenu(menuId) {
        window.location.href = "<%=path%>/menuServlet?type=2&menuId=" + menuId;
    }

    function deleteMenu(menuId) {
        if (window.confirm("本当に削除してもよろしいでしょうか？")) {
            window.location.href = "<%=path%>/menuServlet?type=3&menuId=" + menuId;
        }
    }

</script>
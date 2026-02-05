<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2026/01/15
  Time: 20:18
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>役割追加</title>
</head>
<body>
<form id="form" method="post" action="<%=path%>/roleServlet">
    <input type="hidden" value="1" name="type"/>
    <input type="hidden" value="${flag}" name="flag" id="flag"/>
    <input type="hidden" value="${role.roleId}" name="roleId"/>
    役割名称:<input type="text" id="roleName" name="roleName" value="${role.roleName}"/>　<br>
    <button type="button" onclick="add();">保存</button>
    <button type="button" onclick="cancel();">取消</button>
</form>
</body>
</html>

<script>
    function add() {

        var roleName = document.getElementById("roleName").value;

        if (roleName == null || roleName == '') {
            alert("役割を入力してください!");
            return;
        }

        document.getElementById("form").submit();

    }

    function cancel() {
        window.location.href = "<%=path%>/roleServlet?type=0";
    }
</script>
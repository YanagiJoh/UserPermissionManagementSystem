<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2025/11/07
  Time: 20:30
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>システムログイン</title>
</head>
<body>
    <form method="post" id="form" action="<%=path%>/loginServlet">
    <input type="text" id="username" name="username" value="${username}" placeholder="ユーザー名を入力してください" />
    <input type="password" id="password" name="password" placeholder="パスワードを入力してください" />
    <button type="submit" name="loginButton" onclick="loginVerify();">ログイン</button>
        ${error}
    </form>
</html>

<script>
    function loginVerify(){

        var username = document.getElementById("username").value;
        var passwrod = document.getElementById("password").value;

        if(username == ''){
            alert('ユーザー名の入力は必須です!');
            return;
        }

        if(passwrod == ''){
            alert('パスワードの入力は必須です!');
            return;
        }

        document.getElementById("form").submit();

    }
</script>

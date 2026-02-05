<%--
  Created by IntelliJ IDEA.
  User: 楊　盛
  Date: 2025/11/29
  Time: 17:12
  To change this template use File | Settings | File Templates.
--%>
<% String path = request.getContextPath(); %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ユーザー追加</title>
</head>
<body>
    <form id="form" method="post" action="<%=path%>/userServlet">
        <input type="hidden" value="1" name="type" />
        <input type="hidden" value="${flag}" name="flag" id="flag"/>
    ユーザーID:<input type="text" id="userId" name="userId" value="${user.userId}"/><br>
    パスワード:<input type="password" id="userPassword" name="userPassword" value="${user.userPassword}"/><br>
    名前:<input type="text" id="userName" name="userName" value="${user.userName}"/>　<br>
    性別:<input type="radio" id="gender1" name="gender" value="1"  ${user.gender == 1 ? 'checked="checked"' : ''}/>　男　<input type="radio" id="gender2" name="gender" value="2" ${user.gender == 2 ? 'checked="checked"' : ''}/>　女　<br>
    役割:<select id="roleId" name="roleId">
            <option value="">選択してください</option>
        <c:forEach items="${roleList}" var="r">
           <option value="${r.roleId}" <c:if test="${user.roleId == r.roleId}">selected</c:if>>${r.roleName}</option>
        </c:forEach>
        </select><br>
        <button type="button" onclick="add();">保存</button>
        <button type="button" onclick="cancel();">取消</button>
    </form>
</body>
</html>

<script>
    function add(){
        var flag = document.getElementById("flag").value;
        var userId = document.getElementById("userId").value;
        var userPassword = document.getElementById("userPassword").value;
        var roleId = document.getElementById("roleId").value;
        if(userId == null || userId == ''){
            alert("ユーザーIDを入力してください!");
            return;
        }
        if(userPassword == null || userPassword == ''){
            alert("パスワードを入力してください!");
            return;
        }
        if(roleId == null || roleId == ''){
            alert("役割を選択してください!");
            return;
        }

        var ret;
        if(flag != "1"){
            var url = '<%=path%>/userServlet',params = 'type=4&userId=' + userId;
            ret = getDataByAjax(url,params);
        }else{
            ret = "1";
        }

        if(ret == "1"){
            document.getElementById("form").submit();
        }else{
            alert("ユーザーIDは既に存在しますので再度入力してください!");
            return;
        }

    }

    function cancel(){
        window.location.href = "<%=path%>/userServlet?type=0";
    }

    function getDataByAjax(url,params){
        var ajaxObj = null;
        if(window.ActiveXObject){
            ajaxObj = new ActiveXObject("Microsoft.XMLHTTP");
        } else {
            ajaxObj = new XMLHttpRequest();
        }
        ajaxObj.open('POST',url,false);
        ajaxObj.setRequestHeader("Content-Type","application/x-www-form-urlencoded");
        ajaxObj.send(params);
        return ajaxObj.responseText;
    }
</script>

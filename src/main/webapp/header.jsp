<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>得点管理システム</title>
</head>
<body>
<header>
<h1>得点管理システム</h1>

<c:if test="${not empty sessionScope.teacher}">
    <p>
        ようこそ、${sessionScope.teacher.name} 様 
        <a href="<%= request.getContextPath() %>/login_logout/Logout.action">ログアウト</a>
    </p>
</c:if>
</header> 
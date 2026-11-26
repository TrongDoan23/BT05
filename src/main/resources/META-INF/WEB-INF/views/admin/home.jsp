<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Quản trị - Tổng quan</title>
</head>
<body>
<h2>Trang quản trị</h2>
<p>Bạn đã đăng nhập với quyền <strong><c:out value="${sessionScope.currentUser.role}"/></strong>.</p>
</body>
</html>

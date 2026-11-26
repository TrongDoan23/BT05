<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Trang chủ</title>
</head>
<body>
<div class="p-5 bg-white rounded shadow-sm">
    <h1>Trang chủ</h1>
    <c:choose>
        <c:when test="${not empty sessionScope.currentUser}">
            <p class="lead">Bạn đã đăng nhập với tài khoản
                <strong><c:out value="${sessionScope.currentUser.username}"/></strong>.</p>
        </c:when>
        <c:otherwise>
            <p class="lead">Bạn chưa đăng nhập. Hãy <a href="<c:url value='/login'/>">đăng nhập</a>
                hoặc <a href="<c:url value='/register'/>">đăng ký</a>.</p>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>

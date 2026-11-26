<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title><sitemesh:write property="title"/></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="<c:url value='/static/css/style.css'/>" rel="stylesheet">
    <sitemesh:write property="head"/>
</head>
<body class="bg-light">
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="<c:url value='/'/>">Spring Boot JSP</a>
        <div class="ms-auto d-flex align-items-center text-white">
            <c:choose>
                <c:when test="${not empty sessionScope.currentUser}">
                    <span class="me-3">Xin chào, <strong><c:out value="${sessionScope.currentUser.fullname}"/></strong>
                        (<c:out value="${sessionScope.currentUser.role}"/>)</span>
                    <a class="btn btn-outline-light btn-sm" href="<c:url value='/logout'/>">Đăng xuất</a>
                </c:when>
                <c:otherwise>
                    <a class="btn btn-outline-light btn-sm me-2" href="<c:url value='/login'/>">Đăng nhập</a>
                    <a class="btn btn-primary btn-sm" href="<c:url value='/register'/>">Đăng ký</a>
                </c:otherwise>
            </c:choose>
        </div>
    </div>
</nav>

<main class="container py-4">
    <sitemesh:write property="body"/>
</main>
</body>
</html>

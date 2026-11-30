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
<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="<c:url value='/admin/home'/>">Quản trị</a>
        <div class="d-flex align-items-center text-white">
            <span class="me-3">Xin chào, <strong><c:out value="${sessionScope.currentUser.fullname}"/></strong></span>
            <a class="btn btn-outline-light btn-sm me-2" href="<c:url value='/'/>">Về trang web</a>
            <a class="btn btn-danger btn-sm" href="<c:url value='/logout'/>">Đăng xuất</a>
        </div>
    </div>
</nav>
<div class="container-fluid">
    <div class="row">
        <aside class="col-md-2 bg-light border-end min-vh-100 p-3">
            <ul class="nav flex-column">
                <li class="nav-item"><a class="nav-link" href="<c:url value='/admin/home'/>">Tổng quan</a></li>
                <li class="nav-item"><a class="nav-link" href="<c:url value='/admin/categories'/>">Quản lý danh mục</a></li>
                <li class="nav-item"><a class="nav-link" href="<c:url value='/admin/users'/>">Quản lý người dùng</a></li>
            </ul>
        </aside>
        <main class="col-md-10 p-4">
            <sitemesh:write property="body"/>
        </main>
    </div>
</div>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

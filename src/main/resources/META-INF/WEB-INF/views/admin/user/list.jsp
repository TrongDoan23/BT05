<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Quản lý người dùng</title>
</head>
<body>
<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="mb-0">Quản lý người dùng</h2>
    <a class="btn btn-success" href="<c:url value='/admin/users/add'/>">+ Thêm người dùng</a>
</div>

<c:if test="${not empty success}">
    <div class="alert alert-success alert-dismissible fade show"><c:out value="${success}"/>
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
</c:if>
<c:if test="${not empty error}">
    <div class="alert alert-danger"><c:out value="${error}"/></div>
</c:if>

<form method="get" action="<c:url value='/admin/users'/>" class="row g-2 mb-3">
    <div class="col-md-6">
        <input type="text" name="keyword" class="form-control"
               placeholder="Tìm theo tên đăng nhập, họ tên hoặc email..."
               value="<c:out value='${keyword}'/>">
    </div>
    <div class="col-auto">
        <button type="submit" class="btn btn-primary">Tìm kiếm</button>
        <a class="btn btn-outline-secondary" href="<c:url value='/admin/users'/>">Làm mới</a>
    </div>
</form>

<div class="table-responsive bg-white shadow-sm rounded">
    <table class="table table-hover table-bordered align-middle mb-0">
        <thead class="table-dark">
        <tr>
            <th style="width:60px">STT</th>
            <th>Tên đăng nhập</th>
            <th>Họ tên</th>
            <th>Email</th>
            <th>Điện thoại</th>
            <th>Vai trò</th>
            <th>Trạng thái</th>
            <th style="width:170px">Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="u" items="${users}" varStatus="st">
            <tr>
                <td>${currentPage * size + st.count}</td>
                <td><c:out value="${u.username}"/></td>
                <td><c:out value="${u.fullname}"/></td>
                <td><c:out value="${u.email}"/></td>
                <td><c:out value="${u.phone}"/></td>
                <td>
                    <span class="badge ${u.role == 'ADMIN' ? 'bg-danger' : 'bg-secondary'}"><c:out value="${u.role}"/></span>
                </td>
                <td>
                    <span class="badge ${u.active ? 'bg-success' : 'bg-dark'}">${u.active ? 'Hoạt động' : 'Đã khóa'}</span>
                </td>
                <td>
                    <a class="btn btn-sm btn-warning" href="<c:url value='/admin/users/edit/${u.id}'/>">Sửa</a>
                    <c:if test="${u.id != currentUserId}">
                        <form class="d-inline" method="post"
                              action="<c:url value='/admin/users/delete/${u.id}'/>"
                              onsubmit="return confirm('Bạn có chắc muốn xóa người dùng này?');">
                            <input type="hidden" name="keyword" value="<c:out value='${keyword}'/>">
                            <input type="hidden" name="page" value="${currentPage}">
                            <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                        </form>
                    </c:if>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty users}">
            <tr><td colspan="8" class="text-center text-muted py-4">Không có người dùng nào</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<div class="mt-3">
    <%@ include file="/commons/pagination.jsp" %>
</div>
</body>
</html>

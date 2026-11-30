<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Quản lý danh mục</title>
</head>
<body>
<div class="d-flex justify-content-between align-items-center mb-3">
    <h2 class="mb-0">Quản lý danh mục</h2>
    <a class="btn btn-success" href="<c:url value='/admin/categories/add'/>">+ Thêm danh mục</a>
</div>

<c:if test="${not empty success}">
    <div class="alert alert-success alert-dismissible fade show"><c:out value="${success}"/>
        <button type="button" class="btn-close" data-bs-dismiss="alert"></button></div>
</c:if>
<c:if test="${not empty error}">
    <div class="alert alert-danger"><c:out value="${error}"/></div>
</c:if>

<form method="get" action="<c:url value='/admin/categories'/>" class="row g-2 mb-3">
    <div class="col-md-6">
        <input type="text" name="keyword" class="form-control" placeholder="Tìm theo tên hoặc mô tả danh mục..."
               value="<c:out value='${keyword}'/>">
    </div>
    <div class="col-auto">
        <button type="submit" class="btn btn-primary">Tìm kiếm</button>
        <a class="btn btn-outline-secondary" href="<c:url value='/admin/categories'/>">Làm mới</a>
    </div>
</form>

<div class="table-responsive bg-white shadow-sm rounded">
    <table class="table table-hover table-bordered align-middle mb-0">
        <thead class="table-dark">
        <tr>
            <th style="width:70px">STT</th>
            <th style="width:80px">ID</th>
            <th>Tên danh mục</th>
            <th>Mô tả</th>
            <th style="width:190px">Thao tác</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="cat" items="${categories}" varStatus="st">
            <tr>
                <td>${currentPage * size + st.count}</td>
                <td>${cat.id}</td>
                <td><c:out value="${cat.name}"/></td>
                <td><c:out value="${cat.description}"/></td>
                <td>
                    <a class="btn btn-sm btn-warning"
                       href="<c:url value='/admin/categories/edit/${cat.id}'/>">Sửa</a>
                    <form class="d-inline" method="post"
                          action="<c:url value='/admin/categories/delete/${cat.id}'/>"
                          onsubmit="return confirm('Bạn có chắc muốn xóa danh mục này?');">
                        <input type="hidden" name="keyword" value="<c:out value='${keyword}'/>">
                        <input type="hidden" name="page" value="${currentPage}">
                        <button type="submit" class="btn btn-sm btn-danger">Xóa</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty categories}">
            <tr><td colspan="5" class="text-center text-muted py-4">Không có danh mục nào</td></tr>
        </c:if>
        </tbody>
    </table>
</div>

<div class="mt-3">
    <%@ include file="/commons/pagination.jsp" %>
</div>
</body>
</html>

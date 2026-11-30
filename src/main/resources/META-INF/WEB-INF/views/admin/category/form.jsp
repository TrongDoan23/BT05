<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<c:set var="isEdit" value="${not empty categoryForm.id}"/>
<html>
<head>
    <title>${isEdit ? 'Sửa danh mục' : 'Thêm danh mục'}</title>
</head>
<body>
<h2 class="mb-3">${isEdit ? 'Sửa danh mục' : 'Thêm danh mục'}</h2>

<div class="card shadow-sm" style="max-width:640px">
    <div class="card-body">
        <form:form method="post" action="${pageContext.request.contextPath}/admin/categories/save"
                   modelAttribute="categoryForm">
            <form:hidden path="id"/>
            <div class="mb-3">
                <label class="form-label">Tên danh mục *</label>
                <form:input path="name" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="name" cssClass="invalid-feedback d-block"/>
            </div>
            <div class="mb-3">
                <label class="form-label">Mô tả</label>
                <form:textarea path="description" rows="3" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="description" cssClass="invalid-feedback d-block"/>
            </div>
            <button type="submit" class="btn btn-primary">${isEdit ? 'Cập nhật' : 'Thêm mới'}</button>
            <a class="btn btn-secondary" href="<c:url value='/admin/categories'/>">Quay lại</a>
        </form:form>
    </div>
</div>
</body>
</html>

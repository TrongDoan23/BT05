<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<c:set var="isEdit" value="${not empty userForm.id}"/>
<html>
<head>
    <title>${isEdit ? 'Sửa người dùng' : 'Thêm người dùng'}</title>
</head>
<body>
<h2 class="mb-3">${isEdit ? 'Sửa người dùng' : 'Thêm người dùng'}</h2>

<div class="card shadow-sm" style="max-width:680px">
    <div class="card-body">
        <form:form method="post" action="${pageContext.request.contextPath}/admin/users/save"
                   modelAttribute="userForm">
            <form:hidden path="id"/>

            <div class="mb-3">
                <label class="form-label">Tên đăng nhập *</label>
                <c:choose>
                    <c:when test="${isEdit}">
                        <form:input path="username" cssClass="form-control" readonly="true"/>
                    </c:when>
                    <c:otherwise>
                        <form:input path="username" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                    </c:otherwise>
                </c:choose>
                <form:errors path="username" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Họ và tên *</label>
                <form:input path="fullname" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="fullname" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Email *</label>
                <form:input path="email" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="email" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Số điện thoại</label>
                <form:input path="phone" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="phone" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Mật khẩu <c:choose>
                    <c:when test="${isEdit}">(để trống nếu không đổi)</c:when>
                    <c:otherwise>*</c:otherwise></c:choose></label>
                <form:password path="password" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                <form:errors path="password" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="mb-3">
                <label class="form-label">Vai trò</label>
                <form:select path="role" cssClass="form-select" cssErrorClass="form-select is-invalid">
                    <form:option value="USER" label="USER"/>
                    <form:option value="ADMIN" label="ADMIN"/>
                </form:select>
                <form:errors path="role" cssClass="invalid-feedback d-block"/>
            </div>

            <div class="form-check mb-3">
                <form:checkbox path="active" cssClass="form-check-input" id="activeCheck"/>
                <label class="form-check-label" for="activeCheck">Tài khoản hoạt động</label>
                <form:errors path="active" cssClass="invalid-feedback d-block"/>
            </div>

            <button type="submit" class="btn btn-primary">${isEdit ? 'Cập nhật' : 'Thêm mới'}</button>
            <a class="btn btn-secondary" href="<c:url value='/admin/users'/>">Quay lại</a>
        </form:form>
    </div>
</div>
</body>
</html>

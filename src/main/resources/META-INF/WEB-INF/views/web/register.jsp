<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Đăng ký</title>
</head>
<body>
<div class="row justify-content-center">
    <div class="col-md-6">
        <div class="card shadow-sm">
            <div class="card-body p-4">
                <h3 class="mb-3 text-center">Đăng ký tài khoản</h3>

                <form:form method="post" action="${pageContext.request.contextPath}/register" modelAttribute="registerForm">
                    <div class="mb-3">
                        <label class="form-label">Tên đăng nhập *</label>
                        <form:input path="username" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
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
                        <label class="form-label">Mật khẩu *</label>
                        <form:password path="password" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="password" cssClass="invalid-feedback d-block"/>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Nhập lại mật khẩu *</label>
                        <form:password path="confirmPassword" cssClass="form-control" cssErrorClass="form-control is-invalid"/>
                        <form:errors path="confirmPassword" cssClass="invalid-feedback d-block"/>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Đăng ký</button>
                </form:form>

                <p class="text-center mt-3 mb-0">Đã có tài khoản?
                    <a href="<c:url value='/login'/>">Đăng nhập</a></p>
            </div>
        </div>
    </div>
</div>
</body>
</html>

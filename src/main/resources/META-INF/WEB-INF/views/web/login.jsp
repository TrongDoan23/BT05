<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/commons/taglib.jsp" %>
<html>
<head>
    <title>Đăng nhập</title>
</head>
<body>
<div class="row justify-content-center">
    <div class="col-md-5">
        <div class="card shadow-sm">
            <div class="card-body p-4">
                <h3 class="mb-3 text-center">Đăng nhập</h3>

                <c:if test="${not empty success}">
                    <div class="alert alert-success"><c:out value="${success}"/></div>
                </c:if>
                <c:if test="${param.logout != null}">
                    <div class="alert alert-info">Bạn đã đăng xuất.</div>
                </c:if>
                <c:if test="${not empty error}">
                    <div class="alert alert-danger"><c:out value="${error}"/></div>
                </c:if>

                <form method="post" action="<c:url value='/login'/>">
                    <div class="mb-3">
                        <label class="form-label">Tên đăng nhập hoặc email</label>
                        <input type="text" name="username" class="form-control"
                               value="<c:out value='${username}'/>" required autofocus>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Mật khẩu</label>
                        <input type="password" name="password" class="form-control" required>
                    </div>
                    <button type="submit" class="btn btn-primary w-100">Đăng nhập</button>
                </form>

                <p class="text-center mt-3 mb-0">Chưa có tài khoản?
                    <a href="<c:url value='/register'/>">Đăng ký</a></p>
            </div>
        </div>
    </div>
</div>
</body>
</html>

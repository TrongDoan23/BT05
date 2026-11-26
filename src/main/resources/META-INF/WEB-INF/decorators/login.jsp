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
<div class="container py-5">
    <div class="text-center mb-4">
        <a href="<c:url value='/'/>" class="h3 text-decoration-none text-dark">Spring Boot JSP</a>
    </div>
    <sitemesh:write property="body"/>
</div>
</body>
</html>

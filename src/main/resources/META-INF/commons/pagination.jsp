<%@ page pageEncoding="UTF-8" %>
<%-- Phan trang dung chung. Can cac thuoc tinh: baseUrl, keyword, currentPage, totalPages, startPage, endPage, totalElements.
     File cha phai da include /commons/taglib.jsp --%>
<c:if test="${totalPages > 1}">
    <nav aria-label="Phân trang">
        <ul class="pagination justify-content-center mb-2">
            <c:url var="firstUrl" value="${baseUrl}">
                <c:param name="keyword" value="${keyword}"/>
                <c:param name="page" value="0"/>
            </c:url>
            <c:url var="prevUrl" value="${baseUrl}">
                <c:param name="keyword" value="${keyword}"/>
                <c:param name="page" value="${currentPage - 1}"/>
            </c:url>
            <c:url var="nextUrl" value="${baseUrl}">
                <c:param name="keyword" value="${keyword}"/>
                <c:param name="page" value="${currentPage + 1}"/>
            </c:url>
            <c:url var="lastUrl" value="${baseUrl}">
                <c:param name="keyword" value="${keyword}"/>
                <c:param name="page" value="${totalPages - 1}"/>
            </c:url>

            <li class="page-item ${currentPage == 0 ? 'disabled' : ''}">
                <a class="page-link" href="<c:out value='${firstUrl}'/>">&laquo;</a>
            </li>
            <li class="page-item ${currentPage == 0 ? 'disabled' : ''}">
                <a class="page-link" href="<c:out value='${prevUrl}'/>">&lsaquo;</a>
            </li>

            <c:forEach begin="${startPage}" end="${endPage}" var="i">
                <c:url var="pageUrl" value="${baseUrl}">
                    <c:param name="keyword" value="${keyword}"/>
                    <c:param name="page" value="${i}"/>
                </c:url>
                <li class="page-item ${i == currentPage ? 'active' : ''}">
                    <a class="page-link" href="<c:out value='${pageUrl}'/>">${i + 1}</a>
                </li>
            </c:forEach>

            <li class="page-item ${currentPage >= totalPages - 1 ? 'disabled' : ''}">
                <a class="page-link" href="<c:out value='${nextUrl}'/>">&rsaquo;</a>
            </li>
            <li class="page-item ${currentPage >= totalPages - 1 ? 'disabled' : ''}">
                <a class="page-link" href="<c:out value='${lastUrl}'/>">&raquo;</a>
            </li>
        </ul>
    </nav>
</c:if>
<p class="text-center text-muted small mb-0">
    Tổng cộng <strong>${totalElements}</strong> bản ghi
    <c:if test="${totalPages > 0}"> - Trang <strong>${currentPage + 1}</strong>/${totalPages}</c:if>
</p>

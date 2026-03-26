<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<header class="guest-header">
    <a href="${pageContext.request.contextPath}/mainMenuView.jsp" class="brand-logo">
        <i class="fas fa-book-reader brand-icon"></i>
        Library System
    </a>

    <a href="${pageContext.request.contextPath}/login.jsp" class="btn-login-header">
        <i class="fas fa-user-lock"></i> Staff Login
    </a>
</header>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">

<link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">

<header class="app-header">
    <a href="${pageContext.request.contextPath}/librarystaff/libraryStaffView.jsp" class="brand-logo">
        <i class="fas fa-book-reader brand-icon"></i>
        Library System
    </a>

    <div class="user-controls">
        <div class="user-info">
            <div class="user-avatar">
                <i class="fas fa-user"></i>
            </div>
            <span>
                Welcome, 
                <span style="color: #333; font-weight: bold;">
                    ${not empty sessionScope.libraryStaff.name ? sessionScope.libraryStaff.name : 'Guest'}
                </span>
            </span>
        </div>

        <a href="${pageContext.request.contextPath}/mainMenuView.jsp" class="btn-logout">
            <i class="fas fa-sign-out-alt"></i>
            Log out
        </a>
    
    </div>
</header>
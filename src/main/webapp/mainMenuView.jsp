<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Library System - Home</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <jsp:include page="reader/header2.jsp" />

    <div class="main-content-padding">
        
        <main class="home-content">
            <h1 class="home-title">Welcome to Library</h1>
            <p class="home-subtitle">Find your favorite books easily</p>
            
            <a href="${pageContext.request.contextPath}/reader/searchDocumentView.jsp" class="btn-big-action">
                <i class="fas fa-search"></i> Search Document
            </a>
        </main>
        
    </div>

</body>
</html>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<c:if test="${empty sessionScope.libraryStaff}">
    <% response.sendRedirect(request.getContextPath() + "/login.jsp?error=AccessDenied"); %>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <title>Staff Menu</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />
    
    <div class="container" style="text-align: center; min-height: 400px; display: flex; flex-direction: column; justify-content: center; margin-top: 60px;">
        
        <h2>Staff Main Menu</h2>
        
        <div style="margin-top: 30px;">
            <a href="${pageContext.request.contextPath}/librarystaff/searchReaderView.jsp" 
               class="btn btn-add" 
               style="font-size: 1.5rem; padding: 20px 50px; border-radius: 50px; box-shadow: 0 4px 10px rgba(40, 167, 69, 0.3);">
                
                <i class="fas fa-hand-holding-book"></i> Lend Document
            </a>
        </div>
        
        </div>
    
</body>
</html>
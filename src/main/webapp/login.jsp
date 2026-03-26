<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Staff Login</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <div class="login-container">
        
        <div class="login-icon">
            <i class="fas fa-user-shield"></i>
        </div>
        
        <h2>Library Staff Login</h2>

        <form action="login" method="post" class="login-form">
            <label for="username"><i class="fas fa-id-badge"></i> Username (Staff ID):</label>
            <input type="text" id="username" name="username" placeholder="Enter your staff ID" required>
            
            <label for="password"><i class="fas fa-lock"></i> Password:</label>
            <input type="password" id="password" name="password" placeholder="Enter your password" required>
            
            <button type="submit" class="btn-login-submit">
                Login <i class="fas fa-sign-in-alt"></i>
            </button>
        </form>

        <c:if test="${not empty errorMessage}">
            <div class="error-message">
                <i class="fas fa-exclamation-circle"></i> ${errorMessage}
            </div>
        </c:if>
        
        <div style="margin-top: 20px;">
            <a href="${pageContext.request.contextPath}/mainMenuView.jsp" class="btn btn-back">
                <i class="fas fa-arrow-left"></i> Back to Home
            </a>
        </div>
    </div>
</body>
</html>
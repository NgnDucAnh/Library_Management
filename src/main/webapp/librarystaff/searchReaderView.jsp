<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<%@ page import="java.time.LocalDate" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<!DOCTYPE html>
<html>
<head>
    <title>Search Reader</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <div class="container" style="margin-top: 60px;">
        <h2>Search Reader</h2>
        
        <form action="${pageContext.request.contextPath}/searchReader" method="get" class="search-form">
            <input type="text" name="keyword" class="search-input" placeholder="Enter reader name or reader id..."/>
            <button type="submit" class="btn btn-search"><i class="fas fa-search"></i> Search</button>
        </form>
        
        <div class="reader-list">
            <c:if test="${not empty listReader}">
                <c:forEach var="reader" items="${listReader}">
                    
                    <c:set var="maxBooks" value="5" />
                    
                    <c:set var="now" value="<%= LocalDate.now() %>" />
                    
                    <c:set var="currentLoan" value="${reader.loanSlips.size()}" /> 
                    <c:set var="isExpired" value="${reader.readerCard.expiryDate.isBefore(now)}" />
                    <c:set var="isFull" value="${currentLoan ge maxBooks}" />
                    <c:set var="isEligible" value="${!isExpired && !isFull}" />

                    <a class="reader-card-link ${!isEligible ? 'disabled' : ''}"
                       <c:if test="${isEligible}">href="${pageContext.request.contextPath}/lending?action=start&readerId=${reader.id}"</c:if> >
                        
                        <div class="reader-card ${isEligible ? 'eligible' : 'ineligible'}">
                            <div class="card-avatar">
                                <i class="fas fa-user"></i>
                            </div>
                            
                            <div class="card-info">
                                <h3 class="card-name">${reader.name}</h3>
                                <p class="card-meta">ID: <b>${reader.id}</b></p>
                                <p class="card-meta">${reader.email} • ${reader.phone}</p>

                                <div class="status-section">
                                    <c:choose>
                                        <c:when test="${isEligible}">
                                            <div class="status-title text-success">
                                                <i class="fas fa-check-circle"></i> Eligible to borrow
                                            </div>
                                        </c:when>
                                        <c:otherwise>
                                            <div class="status-title text-danger">
                                                <i class="fas fa-times-circle"></i> Not eligible to borrow
                                            </div>
                                            <c:if test="${isExpired}">
                                                <p class="status-detail"><i class="fas fa-exclamation-circle"></i> The library card has expired.</p>
                                            </c:if>
                                            <c:if test="${isFull}">
                                                <p class="status-detail"><i class="fas fa-exclamation-circle"></i> You have reached the maximum number of books allowed for borrowing.</p>
                                            </c:if>
                                        </c:otherwise>
                                    </c:choose>
                                    
                                    <p class="card-meta" style="margin-top: 10px;">
                                        Book currently borrowed: <b>${currentLoan}/${maxBooks}</b>
                                    </p>
                                    
                                    <p class="card-meta">
                                        Expiry Date: ${reader.readerCard.expiryDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))}
                                    </p>
                                </div>
                            </div>
                        </div>
                    </a>
                </c:forEach>
            </c:if>
            
            <c:if test="${empty listReader and not empty param.keyword}">
                <p style="text-align: center; color: #777; margin-top: 20px;">No reader found.</p>
            </c:if>
        </div>
        
        <div style="margin-top: 20px; text-align: center;">
             <a href="${pageContext.request.contextPath}/librarystaff/libraryStaffView.jsp" class="btn btn-back">
                <i class="fas fa-arrow-left"></i> Back to Menu
            </a>
        </div>
    </div>
</body>
</html>
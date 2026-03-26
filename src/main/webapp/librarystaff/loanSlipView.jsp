<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<%@ page import="java.time.format.DateTimeFormatter" %>

<%
    request.setAttribute("dateFormatter", DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")); 
    request.setAttribute("dateFormatterShort", DateTimeFormatter.ofPattern("dd/MM/yyyy")); 
%>

<!DOCTYPE html>
<html>
<head>
    <title>Loan Slip</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <div class="no-print">
        <jsp:include page="header.jsp" />
    </div>

    <div class="container-slip" style="margin-top: 60px;">
        <h2><i class="fas fa-file-invoice"></i> Loan Slip Receipt</h2>
        <p style="text-align: center; color: #777; font-style: italic; margin-bottom: 20px;">Library Management System</p>

        <div class="slip-header">
            <div class="slip-info">
                <p>
                    <i class="far fa-calendar-alt"></i> 
                    <b>Borrow Date:</b> ${loanSlip.borrowDate.format(dateFormatter)}
                </p>
                <p>
                    <i class="far fa-calendar-check"></i> 
                    <b>Due Date:</b> ${loanSlip.dueDate.format(dateFormatterShort)}
                </p>
                <p><b>Slip ID:</b> #${loanSlip.id}</p>
            </div>
            
        </div>
        
        <div class="reader-info-box">
            <p><i class="fas fa-user"></i> <b>Reader:</b> ${lendingReader.name}</p>
            <p><i class="fas fa-id-card"></i> <b>ID:</b> ${lendingReader.id}</p>
        </div>
        
        <h3>Borrowed Items</h3>
        
        <table>
            <thead>
                <tr>
                    <th style="width: 50px;">No.</th>
                    <th style="width: 150px;">Copy ID</th>
                    <th>Document Name</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="copy" items="${lendingCart}" varStatus="loop">
                    <tr>
                        <td>${loop.count}</td>
                        <td><b>${copy.id}</b></td>
                        <td>${copy.document.name}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        
        <div class="action-buttons">
             <a href="${pageContext.request.contextPath}/librarystaff/libraryStaffView.jsp" class="btn btn-back">
                <i class="fas fa-arrow-left"></i> Back to Menu
            </a>
            
            <button onclick="window.print()" class="btn btn-print">
                <i class="fas fa-print"></i> Print Slip
            </button>
        </div>
    </div>
</body>
</html>
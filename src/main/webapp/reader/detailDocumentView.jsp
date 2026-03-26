<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Detail Document</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
    
    <style>
        .status-available { color: #28a745; font-weight: bold; }
        .status-loaned { color: #dc3545; font-weight: bold; }
        .detail-section { margin-bottom: 30px; }
        .table-scroll-container {
            max-height: 400px; 
        }
    </style>
</head>
<body>

    <jsp:include page= "header2.jsp" />

    <div class="container" style="margin-top: 60px;">
        
        <h2><i class="fas fa-info-circle"></i> Document Details</h2>

        <c:if test="${not empty document}">
            <div class="detail-section">
                <table>
                    <tr>
                        <th style="width: 200px;"><i class="fas fa-book"></i> Document Name</th>
                        <td style="font-size: 1.2em; color: #2e7d32; font-weight: bold;">${document.name}</td>
                    </tr>
                    <tr>
                        <th><i class="fas fa-user-pen"></i> Author</th>
                        <td>${document.author}</td>
                    </tr>
                    <tr>
                        <th><i class="far fa-calendar-alt"></i> Publication Year</th>
                        <td>${document.publishdate.year}</td>
                    </tr>
                    <tr>
                        <th><i class="fas fa-tags"></i> Genre</th>
                        <td>${document.type}</td>
                    </tr>
                    <tr>
                        <th><i class="fas fa-layer-group"></i> Total Quantity</th>
                        <td><b>${copies.size()}</b> copies</td>
                    </tr>
                </table>
            </div>
        </c:if>

        <h3><i class="fas fa-list-ul"></i> List of Copies</h3>

        <c:if test="${not empty copies}">
            
            <div class="table-scroll-container">
                <table>
                    <thead>
                        <tr>
                            <th style="width: 50px;">No.</th>
                            <th style="width: 150px;">Copy ID</th>
                            <th>Location</th>
                            <th style="text-align: center;">Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="copy" items="${copies}" varStatus="loop">
                            <tr>
                                <td>${loop.count}</td>
                                <td><b>${copy.id}</b></td>
                                <td><i class="fas fa-map-marker-alt"></i> ${copy.location}</td>
                                <td style="text-align: center;">
                                    <c:choose>
                                        <c:when test="${copy.status == 1}">
                                            <span class="status-available"><i class="fas fa-check-circle"></i> Available</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span class="status-loaned"><i class="fas fa-times-circle"></i> On Loan</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            </c:if>

        <c:if test="${empty document}">
            <p style="text-align: center; color: #777; margin-top: 20px;">Document not found.</p>
        </c:if>

        <div style="margin-top: 30px; text-align: center;">
            <a href="javascript:history.back()" class="btn btn-back">
                <i class="fas fa-arrow-left"></i> Back to List
            </a>
        </div>
    </div>
</body>
</html>
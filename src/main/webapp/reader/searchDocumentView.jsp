<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Search Document</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <jsp:include page="header2.jsp" />

    <div class="container" style="margin-top: 60px;"> <h2><i class="fas fa-search"></i> Search Document</h2>

        <form action="${pageContext.request.contextPath}/searchDocument" method="get" class="search-form">
            <input type="text" name="keyword" value="${searchKeyword}" class="search-input" placeholder="Enter document name..."/>
            <button type="submit" class="btn btn-search">
                <i class="fas fa-search"></i> Search
            </button>
        </form>

        <c:if test="${not empty listDocument}">
            
            <div class="table-scroll-container">
                <table>
                    <thead>
                        <tr>
                            <th style="width: 50px;">No.</th>
                            <th style="width: 150px; text-align: center;">Available Quantity</th>
                            <th>Document Name</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="doc" items="${listDocument}" varStatus="loop">
                            <tr>
                                <td>${loop.count}</td>
                                <td style="text-align: center;">
                                    <c:choose>
                                        <c:when test="${doc.availableCopyCount > 0}">
                                            <span style="color: green; font-weight: bold;">${doc.availableCopyCount}</span>
                                        </c:when>
                                        <c:otherwise>
                                            <span style="color: red; font-weight: bold;">0</span>
                                        </c:otherwise>
                                    </c:choose>
                                </td>
                                <td>
                                    <a href="viewDetail?docId=${doc.id}" style="text-decoration: none; color: #0277bd; font-weight: 500;">
                                        <i class="fas fa-book"></i> ${doc.name}
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>
            </c:if>
        
        <c:if test="${empty listDocument and not empty param.keyword}">
            <p style="text-align: center; color: #777; margin-top: 20px;">No documents found matching your keyword.</p>
        </c:if>
        
        <div style="margin-top: 30px;">
            <a href="${pageContext.request.contextPath}/mainMenuView.jsp" class="btn btn-back">
                <i class="fas fa-home"></i> Back to Main Menu
            </a>
        </div>
    </div>
</body>
</html>
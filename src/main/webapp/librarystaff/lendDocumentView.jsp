<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<c:if test="${empty sessionScope.lendingReader}">
    <c:redirect url="searchReaderView.jsp"/>
</c:if>

<!DOCTYPE html>
<html>
<head>
    <title>Lend Document</title>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>

    <jsp:include page="header.jsp" />

    <div class="container" style="margin-top: 60px;">
        <h2>Lend Document</h2>
        
        <c:if test="${not empty lendingReader}">
             <div class="reader-info-box">
                 <i class="fas fa-user-circle"></i> 
                 Reader: <b>${lendingReader.name}</b> &nbsp;|&nbsp; ID: <b>${lendingReader.id}</b>
             </div>
         </c:if>
 
         <form action="${pageContext.request.contextPath}/lending" method="get" class="lend-form">
             <input type="hidden" name="action" value="add"/>
             <label for="copyId">Document Copy ID:</label>
             <input type="text" id="copyId" name="copyId" placeholder="Scan barcode or enter ID..." required />
             <button type="submit" class="btn btn-add"><i class="fas fa-plus"></i> Add</button>
         </form>
         
         <c:if test="${not empty errorMessage}">
             <div class="error-message">
                 <i class="fas fa-exclamation-triangle"></i> ${errorMessage}
             </div>
             <% session.removeAttribute("errorMessage"); %>
         </c:if>

        <h3><i class="fas fa-shopping-cart"></i> Added Documents (${lendingCart.size()})</h3>
        
        <table>
            <thead>
                <tr>
                    <th style="width: 50px;">No.</th>
                    <th style="width: 150px;">Copy ID</th>
                    <th>Document Name</th>
                    <th style="width: 100px; text-align: center;">Action</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="copy" items="${lendingCart}" varStatus="loop">
                    <tr>
                        <td>${loop.count}</td>
                        <td><b>${copy.id}</b></td>
                        <td>${copy.document.name}</td>
                        
                        <td style="text-align: center;">
                             <a href="${pageContext.request.contextPath}/lending?action=delete&copyId=${copy.id}" class="delete-link">
                                <i class="fas fa-trash-alt"></i> Delete
                             </a>
                        </td>
                    </tr>
                </c:forEach>
                
                <c:if test="${empty lendingCart}">
                    <tr>
                        <td colspan="4" style="text-align: center; padding: 20px; color: #777;">
                            No documents added yet.
                        </td>
                    </tr>
                </c:if>
            </tbody>
        </table>
        
        <div class="action-buttons">
            <a href="searchReaderView.jsp" class="btn btn-back">
                <i class="fas fa-arrow-left"></i> Back
            </a> 

            <c:if test="${not empty lendingCart}">
                <a href="${pageContext.request.contextPath}/createLoanSlip" class="btn btn-continue">
                    Continue <i class="fas fa-arrow-right"></i>
                </a>
            </c:if>
        </div>
    </div>
</body>
</html>
package servlet;

import dao.LoanSlipDAO;
import model.DocumentCopy;
import model.LoanSlip;
import model.Reader;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID; // Dùng để tạo ID ngẫu nhiên
import java.time.LocalDateTime;

@WebServlet("/createLoanSlip")
public class LoanSlipServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        Reader reader = (Reader) session.getAttribute("lendingReader");
        List<DocumentCopy> cart = (List<DocumentCopy>) session.getAttribute("lendingCart");

        if (reader == null || cart == null || cart.isEmpty()) {
            response.sendRedirect("libraryStaffView.jsp");
            return;
        }

        LoanSlip loanSlip = new LoanSlip();
        loanSlip.setId("LS_" + System.currentTimeMillis()); 
        loanSlip.setTblReaderId(reader.getId());
        loanSlip.setBorrowDate(LocalDateTime.now());
        loanSlip.setDueDate(LocalDate.now().plusDays(14)); 

        LoanSlipDAO dao = new LoanSlipDAO();
        boolean success = dao.saveLoanSlip(loanSlip, cart);

        if (success) {
            request.setAttribute("loanSlip", loanSlip);
            request.getRequestDispatcher("/librarystaff/loanSlipView.jsp").forward(request, response);            
            session.removeAttribute("lendingReader");
            session.removeAttribute("lendingCart");
        } else {
            response.sendRedirect("lendDocumentView.jsp?error=save_failed");
        }
    }
}
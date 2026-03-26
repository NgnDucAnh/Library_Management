package servlet;

import dao.DocumentCopyDAO;
import dao.ReaderDAO;
import model.DocumentCopy;
import model.Reader;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@WebServlet("/lending")
public class LendingServlet extends HttpServlet {
    private static final int MAX_LOAN_LIMIT = 5; 
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        HttpSession session = request.getSession();

        if ("start".equals(action)) { 
            String readerId = request.getParameter("readerId");
            ReaderDAO readerDAO = new ReaderDAO();
            Reader reader = readerDAO.getReaderById(readerId);

            if (reader == null) {
                 response.sendRedirect("searchReaderView.jsp");
                 return;
            }

            if (reader.getLoanSlips().size() >= MAX_LOAN_LIMIT) {
                request.setAttribute("errorMessage", "This reader has reached the borrowing limit " + MAX_LOAN_LIMIT + " books!");
                request.getRequestDispatcher("searchReader").forward(request, response); 
                return;
            }
            
            List<DocumentCopy> cart = new ArrayList<>();
            session.setAttribute("lendingReader", reader);
            session.setAttribute("lendingCart", cart);
            
            response.sendRedirect(request.getContextPath() + "/librarystaff/lendDocumentView.jsp");

        } else if ("add".equals(action)) { 
            String copyId = request.getParameter("copyId");
  
            Reader reader = (Reader) session.getAttribute("lendingReader");
            List<DocumentCopy> cart = (List<DocumentCopy>) session.getAttribute("lendingCart");
            
            if (cart == null) {
                cart = new ArrayList<>();
            }

            if (reader == null) {
                 response.sendRedirect("searchReaderView.jsp");
                 return;
            }

            int currentBorrowed = reader.getLoanSlips().size();
            int currentInCart = cart.size();
            if (currentBorrowed + currentInCart >= MAX_LOAN_LIMIT) {
                 session.setAttribute("errorMessage", "Cannot add! The reader is only allowed to borrow up to " + MAX_LOAN_LIMIT + " books.");
                 response.sendRedirect(request.getContextPath() + "/librarystaff/lendDocumentView.jsp");
                 return;
            }

            boolean found = false;
            for(DocumentCopy item : cart) { 
                if(item.getId().equals(copyId)) {
                    found = true;
                    break;
                }
            }
            
            if(!found) {
                DocumentCopyDAO copyDAO = new DocumentCopyDAO();
                DocumentCopy copy = copyDAO.getDocumentCopyById(copyId);
                
                if (copy != null) { 
                    cart.add(copy);
                } else {
                    session.setAttribute("errorMessage", "Invalid book code or the book has already been borrowed!");
                }
            } else {
                 session.setAttribute("errorMessage", "This book is already in the cart!");
            }
            session.setAttribute("lendingCart", cart);
            response.sendRedirect(request.getContextPath() + "/librarystaff/lendDocumentView.jsp");

        } else if ("delete".equals(action)) { 
            String copyId = request.getParameter("copyId");
            List<DocumentCopy> cart = (List<DocumentCopy>) session.getAttribute("lendingCart");

            if (cart != null && copyId != null) {
                Iterator<DocumentCopy> iterator = cart.iterator();
                while (iterator.hasNext()) {
                    DocumentCopy copy = iterator.next();
                    if (copy.getId().equals(copyId)) {
                        iterator.remove();
                        break;
                    }
                }
            }
            session.setAttribute("lendingCart", cart);
            response.sendRedirect(request.getContextPath() + "/librarystaff/lendDocumentView.jsp");
        }
    }
}
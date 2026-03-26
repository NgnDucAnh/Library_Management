package servlet;

import dao.DocumentDAO;
import dao.DocumentCopyDAO; // <-- THÊM IMPORT MỚI
import model.Document;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/searchDocument")
public class DocumentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        request.setCharacterEncoding("UTF-8");
        String keyword = request.getParameter("keyword");
        
        DocumentDAO docDAO = new DocumentDAO();
        DocumentCopyDAO copyDAO = new DocumentCopyDAO(); 
        
        List<Document> list = docDAO.searchDocumentByName(keyword);

        for (Document doc : list) {
            int count = copyDAO.getAvailableCopyCount(doc.getId());
            doc.setAvailableCopyCount(count);
        }

        request.setAttribute("listDocument", list);
        request.setAttribute("searchKeyword", keyword); 
        
        request.getRequestDispatcher("/reader/searchDocumentView.jsp").forward(request, response);
    }
}
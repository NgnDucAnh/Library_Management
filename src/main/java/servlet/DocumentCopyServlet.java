package servlet;

import dao.DocumentCopyDAO;
import dao.DocumentDAO;
import model.Document;
import model.DocumentCopy;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/viewDetail")
public class DocumentCopyServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String docId = request.getParameter("docId");

        DocumentDAO docDAO = new DocumentDAO();
        DocumentCopyDAO copyDAO = new DocumentCopyDAO();

        Document doc = docDAO.getDocument(docId);
        List<DocumentCopy> copies = copyDAO.getDocumentCopy(docId);

        request.setAttribute("document", doc);
        request.setAttribute("copies", copies);

        request.getRequestDispatcher("/reader/detailDocumentView.jsp").forward(request, response);
    }
}
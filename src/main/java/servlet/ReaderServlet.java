package servlet;

import dao.ReaderDAO;
import model.Reader;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/searchReader")
public class ReaderServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String keyword = request.getParameter("keyword");
     
            ReaderDAO dao = new ReaderDAO();
            List<Reader> list = dao.searchReader(keyword);
            request.setAttribute("listReader", list);
        
        request.getRequestDispatcher("/librarystaff/searchReaderView.jsp").forward(request, response);
    }
}
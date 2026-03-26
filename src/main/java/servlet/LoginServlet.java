package servlet;

import dao.LibraryStaffDAO;
import model.LibraryStaff;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession; // Quan trọng: Dùng để lưu phiên đăng nhập
import java.io.IOException;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String pass = request.getParameter("password");

        LibraryStaffDAO dao = new LibraryStaffDAO();
        LibraryStaff staff = dao.checkLogin(username, pass);

        if (staff != null) {
            HttpSession session = request.getSession();
            session.setAttribute("libraryStaff", staff);
            response.sendRedirect(request.getContextPath() + "/librarystaff/libraryStaffView.jsp");
            
        } else {
            request.setAttribute("errorMessage", "Sai tên đăng nhập hoặc mật khẩu!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        }
    }
}
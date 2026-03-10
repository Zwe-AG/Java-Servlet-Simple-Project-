package servlet;

import java.io.IOException;

import dao.StudentDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
	// search system 
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("keyword");
        if (keyword == null) {
            keyword = "";
        }

        try {
            StudentDAO dao = new StudentDAO();
            request.setAttribute("keyword", keyword);
            request.setAttribute("list", dao.searchByName(keyword));
            request.getRequestDispatcher("/search.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
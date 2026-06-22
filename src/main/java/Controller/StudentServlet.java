package Controller;

import com.model.Student;
import dao.StudentDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        String action = request.getParameter("action");
        StudentDAO dao = new StudentDAO();
        
        if (action == null) action = "list";
        
        if (action.equals("list")) {
            List<Student> students = dao.getAllStudents();
            session.setAttribute("students", students);
            request.getRequestDispatcher("dashboard.jsp").forward(request, response);
        } 
        else if (action.equals("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            dao.deleteStudent(id);
            session.setAttribute("msg", "Student Deleted Successfully");
            response.sendRedirect("StudentServlet?action=list");
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}
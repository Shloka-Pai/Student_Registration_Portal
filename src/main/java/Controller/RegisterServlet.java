package Controller;

import com.model.Student;
import dao.StudentDAO;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String phone = request.getParameter("phone");
        String address = request.getParameter("address");
        String course = request.getParameter("course");
        
        Student student = new Student(name, email, phone, address, course);
        StudentDAO dao = new StudentDAO();
        
        if (dao.addStudent(student)) {
            request.setAttribute("msg", "Student Registered Successfully");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        } else {
            request.setAttribute("msg", "Registration Failed");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
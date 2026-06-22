package Controller;

import dao.CourseDAO;
import dao.EnrollDAO;
import com.model.Course;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/EnrollServlet")
public class EnrollServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        CourseDAO courseDao = new CourseDAO();
        
        String action = request.getParameter("action");
        
        if (action == null) action = "list";
        
        if (action.equals("list")) {
            List<Course> courses = courseDao.getAllCourses();
            System.out.println("Courses loaded: " + (courses != null ? courses.size() : 0));
            session.setAttribute("courses", courses);
            request.getRequestDispatcher("enroll.jsp").forward(request, response);
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        try {
            String studentIdStr = request.getParameter("studentId");
            String courseIdStr = request.getParameter("courseId");
            
            if (studentIdStr == null || studentIdStr.trim().isEmpty() || 
                courseIdStr == null || courseIdStr.trim().isEmpty()) {
                session.setAttribute("msg", "Please fill all fields!");
                doGet(request, response);
                return;
            }
            
            int studentId = Integer.parseInt(studentIdStr);
            int courseId = Integer.parseInt(courseIdStr);
            
            EnrollDAO dao = new EnrollDAO();
            
            if (dao.isEnrolled(studentId, courseId)) {
                session.setAttribute("msg", "Student Already Enrolled!");
                doGet(request, response);
            } else {
                if (dao.enrollStudent(studentId, courseId)) {
                    session.setAttribute("msg", "Enrolled Successfully!");
                    response.sendRedirect("EnrollServlet?action=list");
                } else {
                    session.setAttribute("msg", "Enrollment Failed!");
                    doGet(request, response);
                }
            }
        } catch (NumberFormatException e) {
            session.setAttribute("msg", "Invalid Student ID or Course ID!");
            doGet(request, response);
        }
    }
}
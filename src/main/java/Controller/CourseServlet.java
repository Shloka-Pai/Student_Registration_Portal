package Controller;

import com.model.Course;
import dao.CourseDAO;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/CourseServlet")
public class CourseServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        String action = request.getParameter("action");
        CourseDAO dao = new CourseDAO();
        
        if (action == null) action = "list";
        
        if (action.equals("list")) {
            List<Course> courses = dao.getAllCourses();
            session.setAttribute("courses", courses);
            request.getRequestDispatcher("viewCourse.jsp").forward(request, response);
        }
        else if (action.equals("delete")) {
            int courseId = Integer.parseInt(request.getParameter("courseId"));
            dao.deleteCourse(courseId);
            session.setAttribute("msg", "Course Deleted Successfully");
            response.sendRedirect("CourseServlet?action=list");
        }
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession();
        
        String courseName = request.getParameter("courseName");
        String courseCode = request.getParameter("courseCode");
        String duration = request.getParameter("duration");
        
        Course course = new Course(courseName, courseCode, duration);
        CourseDAO dao = new CourseDAO();
        
        if (dao.addCourse(course)) {
            session.setAttribute("msg", "Course Added Successfully");
            response.sendRedirect("CourseServlet?action=list");
        } else {
            session.setAttribute("msg", "Failed to Add Course");
            response.sendRedirect("CourseServlet?action=list");
        }
    }
}
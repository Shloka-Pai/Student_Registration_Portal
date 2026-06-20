package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.CourseDAO;
import Model.Course;

@WebServlet("/CourseServlet")
public class CourseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int courseId = Integer.parseInt(request.getParameter("courseId"));
            String courseName = request.getParameter("courseName");
            int credits = Integer.parseInt(request.getParameter("credits"));

            Course c = new Course();

            c.setCourseId(courseId);
            c.setCourseName(courseName);
            c.setCredits(credits);

            CourseDAO dao = new CourseDAO();
            
            dao.addCourse(c);

            response.sendRedirect("success.jsp");

        } catch (Exception e) {
            e.printStackTrace();

            response.sendRedirect("error.jsp");
        }
    }
}
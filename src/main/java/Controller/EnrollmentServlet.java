package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.EnrollmentDAO;
import Model.Enrollment;

@WebServlet("/EnrollmentServlet")
public class EnrollmentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int studentId =
                    Integer.parseInt(request.getParameter("studentId"));

            int courseId =
                    Integer.parseInt(request.getParameter("courseId"));

            Enrollment e = new Enrollment();

            e.setStudentId(studentId);
            e.setCourseId(courseId);

            EnrollmentDAO dao = new EnrollmentDAO();

            dao.enrollStudent(e);

            response.sendRedirect("success.jsp");

        } catch (Exception ex) {

            ex.printStackTrace();

            response.sendRedirect("error.jsp");
        }
    }
}
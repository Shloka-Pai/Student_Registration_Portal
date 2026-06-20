package Controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.StudentDAO;
import Model.Student;

@WebServlet("/StudentServlet")
public class StudentServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int studentId =
                    Integer.parseInt(request.getParameter("studentId"));

            String studentName =
                    request.getParameter("studentName");

            String email =
                    request.getParameter("email");

            String phone =
                    request.getParameter("phone");

            String department =
                    request.getParameter("department");

            Student s = new Student();

            s.setStudentId(studentId);
            s.setStudentName(studentName);
            s.setEmail(email);
            s.setPhone(phone);
            s.setDepartment(department);

            StudentDAO dao = new StudentDAO();

            dao.addStudent(s);

            response.sendRedirect("success.jsp");

        } catch (Exception e) {

            e.printStackTrace();

            response.sendRedirect("error.jsp");
        }
    }
}
package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Student;
import model.StudentDAO;

@WebServlet("/UpdateStudentServlet")
public class UpdateStudentServlet extends HttpServlet {

    // Step 1: Load existing student data and show in form
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        try {
            Student st = new StudentDAO().getStudentById(id);
            req.setAttribute("student", st);
            req.getRequestDispatcher("updateStudent.jsp").forward(req, resp);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Step 2: Handle form submission (POST update)
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));
        String course = req.getParameter("course");
        int marks = Integer.parseInt(req.getParameter("marks"));

        Student st = new Student();
        st.setId(id);
        st.setName(name);
        st.setAge(age);
        st.setCourse(course);
        st.setMarks(marks);

        try {
            new StudentDAO().updateStudent(st);
            resp.sendRedirect("ListStudentServlet");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

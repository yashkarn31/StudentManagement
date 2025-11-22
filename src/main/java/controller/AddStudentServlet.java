package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Student;
import model.StudentDAO;

@WebServlet("/AddStudentServlet")
public class AddStudentServlet extends HttpServlet
{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
//		int id= Integer.parseInt(req.getParameter("id"));
		String name= req.getParameter("name");
		int age= Integer.parseInt(req.getParameter("age"));
		String course= req.getParameter("course");
		int marks= Integer.parseInt(req.getParameter("marks"));
		
		Student s= new Student();
//		s.setId(id);
		s.setName(name);
		s.setAge(age);
		s.setCourse(course);
		s.setMarks(marks);
		
		try
		{
			new StudentDAO().addStudent(s);
			resp.sendRedirect("ListStudentServlet");
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
}

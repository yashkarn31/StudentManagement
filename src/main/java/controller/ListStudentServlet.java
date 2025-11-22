package controller;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.StudentDAO;

@WebServlet("/ListStudentServlet")
public class ListStudentServlet extends HttpServlet
{

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
		try {
			req.setAttribute("students", new StudentDAO().getAllStudents());
			req.getRequestDispatcher("viewStudents.jsp").forward(req, resp);
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
	
}

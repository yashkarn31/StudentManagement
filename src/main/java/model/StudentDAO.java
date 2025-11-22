package model;

import java.sql.*;
import java.util.*;
public class StudentDAO 
{
	private static String url="jdbc:postgresql://localhost:5432/studentmanagement?user=postgres&password=123";

	private Connection getConn() throws Exception
	{
		Class.forName("org.postgresql.Driver");
		return DriverManager.getConnection(url);
	}
	
	public void addStudent(Student st) throws Exception
	{
		Connection con= getConn();
		String sql="INSERT into students(name, age, course, marks) VALUES(?, ?, ?, ?)";
		PreparedStatement pstm= con.prepareStatement(sql);
//		pstm.setInt(1, st.getId());
		pstm.setString(1, st.getName());
		pstm.setInt(2, st.getAge());
		pstm.setString(3, st.getCourse());
		pstm.setInt(4, st.getMarks());
		pstm.executeUpdate();
	}
	
	public void deleteStudent(int id) throws Exception {
	    Connection con = getConn();
	    String sql = "DELETE FROM students WHERE id = ?";
	    PreparedStatement pstm = con.prepareStatement(sql);
	    pstm.setInt(1, id);
	    pstm.executeUpdate();
	}
	
	public void updateStudent(Student st) throws Exception {
	    Connection con = getConn();
	    String sql = "UPDATE students SET name=?, age=?, course=?, marks=? WHERE id=?";
	    PreparedStatement pstm = con.prepareStatement(sql);

	    pstm.setString(1, st.getName());
	    pstm.setInt(2, st.getAge());
	    pstm.setString(3, st.getCourse());
	    pstm.setInt(4, st.getMarks());
	    pstm.setInt(5, st.getId());

	    pstm.executeUpdate();
	}
	
	public Student getStudentById(int id) throws Exception {
	    Connection con = getConn();
	    String sql = "SELECT * FROM students WHERE id=?";
	    PreparedStatement pstm = con.prepareStatement(sql);
	    pstm.setInt(1, id);

	    ResultSet rs = pstm.executeQuery();

	    Student st = null;

	    if (rs.next()) {
	        st = new Student();
	        st.setId(rs.getInt("id"));
	        st.setName(rs.getString("name"));
	        st.setAge(rs.getInt("age"));
	        st.setCourse(rs.getString("course"));
	        st.setMarks(rs.getInt("marks"));
	    }

	    return st;
	}


	public List<Student> getAllStudents() throws Exception
	{
		List<Student> list=new ArrayList<>();
		Connection con= getConn();
		String sql="SELECT * FROM students";
		PreparedStatement pstm= con.prepareStatement(sql);
		ResultSet set= pstm.executeQuery();
		
		while(set.next())
		{
			Student s= new Student();
			s.setId(set.getInt("id"));
			s.setName(set.getString("name"));
			s.setAge(set.getInt("age"));
			s.setCourse(set.getString("course"));
			s.setMarks(set.getInt("marks"));
			list.add(s);
		}
		return list;
	}
	
	public boolean checkAdmin(String user, String pass) throws Exception {
	    Connection con = getConn();
	    String sql = "SELECT * FROM admin WHERE username=? AND password=?";
	    PreparedStatement pstm = con.prepareStatement(sql);
	    pstm.setString(1, user);
	    pstm.setString(2, pass);

	    ResultSet rs = pstm.executeQuery();

	    return rs.next();  // true = login success
	}

	
}

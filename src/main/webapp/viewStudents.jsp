<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.*, model.Student" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>

<%
    if (session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<nav class="navbar navbar-expand-lg navbar-dark bg-primary">
    <div class="container-fluid">
        <a class="navbar-brand" href="ListStudentServlet">Student Management</a>

        <div class="d-flex">
            <a href="addStudent.jsp" class="btn btn-light me-2">Add Student</a>
            <a href="LogoutServlet" class="btn btn-danger">Logout</a>
        </div>
    </div>
</nav>

<div class="container mt-5">

    <h3 class="text-center mb-4">Student List</h3>

    <table class="table table-bordered table-striped table-hover">
        <thead class="table-dark">
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Age</th>
            <th>Course</th>
            <th>Marks</th>
            <th>Delete</th>
            <th>Update</th>
        </tr>
        </thead>

        <tbody>
        <%
            List<Student> list = (List<Student>) request.getAttribute("students");
            for(Student s : list){
        %>
        <tr>
            <td><%= s.getId() %></td>
            <td><%= s.getName() %></td>
            <td><%= s.getAge() %></td>
            <td><%= s.getCourse() %></td>
            <td><%= s.getMarks() %></td>

            <td>
                <a href="DeleteStudentServlet?id=<%= s.getId() %>" 
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('Are you sure you want to delete?');">
                   Delete
                </a>
            </td>

            <td>
                <a href="UpdateStudentServlet?id=<%= s.getId() %>" 
                   class="btn btn-warning btn-sm">
                   Update
                </a>
            </td>
        </tr>
        <% } %>
        </tbody>
    </table>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

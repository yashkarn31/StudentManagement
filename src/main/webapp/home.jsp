<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home - Student Management System</title>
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
        <a class="navbar-brand" href="home.jsp">Student Management</a>

        <div class="d-flex">
            <a href="addStudent.jsp" class="btn btn-light me-2">Add Student</a>
            <a href="ListStudentServlet" class="btn btn-warning me-2">View Students</a>
            <a href="LogoutServlet" class="btn btn-danger">Logout</a>
        </div>
    </div>
</nav>

<div class="container mt-5">

    <div class="row justify-content-center">
        <div class="col-md-8">

            <div class="card shadow p-4">
                <h2 class="text-center text-primary mb-3">Welcome, <%= session.getAttribute("username") %> 👋</h2>

                <p class="text-center fs-5 mb-4">
                    This is your admin dashboard for the Student Management System.
                </p>

                <div class="row text-center">
                    <div class="col-md-4 mb-3">
                        <a href="addStudent.jsp" class="btn btn-success btn-lg w-100">
                            ➕ Add Student
                        </a>
                    </div>

                    <div class="col-md-4 mb-3">
                        <a href="ListStudentServlet" class="btn btn-primary btn-lg w-100">
                            📄 View Students
                        </a>
                    </div>

                    <div class="col-md-4 mb-3">
                        <a href="LogoutServlet" class="btn btn-danger btn-lg w-100">
                            🚪 Logout
                        </a>
                    </div>
                </div>

            </div>

        </div>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

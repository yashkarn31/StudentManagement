<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #4b6cb7, #182848);
            height: 100vh;
            color: white;
        }
        .card-custom {
            border-radius: 15px;
        }
    </style>
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="height: 100vh;">

    <div class="card card-custom shadow p-4 bg-light text-dark" style="width: 420px;">

        <h2 class="text-center text-primary mb-3">Student Management System</h2>

        <p class="text-center mb-4">
            Manage Students, Update Data, View Records & Much More.
        </p>

        <div class="text-center">
            <a href="login.jsp" class="btn btn-primary btn-lg w-100">Login as Admin</a>
        </div>

    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

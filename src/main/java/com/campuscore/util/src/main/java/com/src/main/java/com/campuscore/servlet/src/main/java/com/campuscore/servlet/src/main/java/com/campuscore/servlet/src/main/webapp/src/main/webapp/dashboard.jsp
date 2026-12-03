
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (session.getAttribute("username") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>CampusCore | Dashboard</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <style>
        * {
            box-sizing: border-box;
        }

        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f1f5f9;
            color: #1e293b;
        }

        header {
            background: #1e293b;
            color: white;
            padding: 20px 35px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }

        header h2 {
            margin: 0;
        }

        header a {
            color: white;
            text-decoration: none;
            background: #dc2626;
            padding: 9px 15px;
            border-radius: 5px;
        }

        .container {
            padding: 30px;
        }

        .welcome {
            margin-bottom: 25px;
        }

        .cards {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
            gap: 20px;
        }

        .card {
            background: white;
            padding: 25px;
            border-radius: 10px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.06);
        }

        .card h3 {
            color: #64748b;
            font-size: 16px;
        }

        .card h1 {
            color: #2563eb;
            font-size: 32px;
        }

        .menu {
            margin-top: 30px;
            display: flex;
            flex-wrap: wrap;
            gap: 12px;
        }

        .menu a {
            text-decoration: none;
            background: #2563eb;
            color: white;
            padding: 12px 18px;
            border-radius: 6px;
        }

        .menu a:hover {
            background: #1d4ed8;
        }
    </style>
</head>

<body>

    <header>
        <h2>CampusCore</h2>
        <a href="logout">Logout</a>
    </header>

    <div class="container">

        <div class="welcome">
            <h2>Welcome, <%= session.getAttribute("username") %>!</h2>
            <p>Student Management Dashboard</p>
        </div>

        <div class="cards">

            <div class="card">
                <h3>Total Students</h3>
                <h1>${studentCount}</h1>
            </div>

            <div class="card">
                <h3>Total Faculty</h3>
                <h1>${facultyCount}</h1>
            </div>

            <div class="card">
                <h3>Total Courses</h3>
                <h1>${courseCount}</h1>
            </div>

            <div class="card">
                <h3>Total Departments</h3>
                <h1>${departmentCount}</h1>
            </div>

        </div>

        <div class="menu">
            <a href="students">Manage Students</a>
            <a href="attendance">Attendance</a>
            <a href="marks">Marks</a>
        </div>

    </div>

</body>
</html>

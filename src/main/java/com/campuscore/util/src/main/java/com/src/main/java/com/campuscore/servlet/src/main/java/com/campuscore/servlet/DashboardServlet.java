
package com.campuscore.servlet;

import com.campuscore.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String[] tables = {
            "students", "faculty", "courses", "departments"
        };

        String[] attributes = {
            "studentCount", "facultyCount",
            "courseCount", "departmentCount"
        };

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement()) {

            for (int i = 0; i < tables.length; i++) {
                String sql = "SELECT COUNT(*) FROM " + tables[i];

                try (ResultSet rs = stmt.executeQuery(sql)) {
                    if (rs.next()) {
                        request.setAttribute(attributes[i], rs.getInt(1));
                    }
                }
            }

            request.getRequestDispatcher("dashboard.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load dashboard.");
        }
    }
}

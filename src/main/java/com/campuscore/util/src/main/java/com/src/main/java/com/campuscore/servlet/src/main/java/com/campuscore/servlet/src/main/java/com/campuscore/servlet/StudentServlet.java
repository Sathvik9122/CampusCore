
package com.campuscore.servlet;

import com.campuscore.util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        String sql = "SELECT s.*, d.department_name, c.course_name "
                + "FROM students s "
                + "LEFT JOIN departments d ON s.department_id = d.department_id "
                + "LEFT JOIN courses c ON s.course_id = c.course_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            request.setAttribute("students", rs);
            request.getRequestDispatcher("students.jsp")
                    .forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(
                    HttpServletResponse.SC_INTERNAL_SERVER_ERROR,
                    "Unable to load student records.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN,
                    "Only admin can manage student records.");
            return;
        }

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            String sql = "INSERT INTO students "
                    + "(enrollment_no, student_name, dob, email, phone, "
                    + "department_id, course_id, semester) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (Connection con = DBConnection.getConnection();
                 PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, request.getParameter("enrollment_no"));
                ps.setString(2, request.getParameter("student_name"));
                ps.setString(3, request.getParameter("dob"));
                ps.setString(4, request.getParameter("email"));
                ps.setString(5, request.getParameter("phone"));
                ps.setInt(6, Integer.parseInt(
                        request.getParameter("department_id")));
                ps.setInt(7, Integer.parseInt(
                        request.getParameter("course_id")));
                ps.setInt(8, Integer.parseInt(
                        request.getParameter("semester")));

                ps.executeUpdate();
                response.sendRedirect("students");

            } catch (Exception e) {
                e.printStackTrace();
                response.sendError(
                        HttpServletResponse.SC_BAD_REQUEST,
                        "Unable to add student. Check the submitted details.");
            }
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Invalid action.");
        }
    }
}

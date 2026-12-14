package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

@WebServlet("/searchstudent")
public class SearchStudentServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            int id = Integer.parseInt(request.getParameter("id"));

            StudentDAO dao = new StudentDAO();
            ResultSet rs = dao.searchStudent(id);

            if (rs != null && rs.next()) {
                HtmlTemplate.writePageStart(out, "Search Result", true);
                out.println("<main class=\"container\">");
                out.println("    <div class=\"page-header\">");
                out.println("        <div>");
                out.println("            <h1>Student Details</h1>");
                out.println("            <p>Search result for Student ID #" + id + "</p>");
                out.println("        </div>");
                out.println("        <a href=\"student.html\" class=\"btn btn-primary\">&larr; Back to Dashboard</a>");
                out.println("    </div>");

                HtmlTemplate.writeStudentTableStart(out);
                HtmlTemplate.writeStudentRow(
                    out,
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getInt("marks")
                );
                HtmlTemplate.writeStudentTableEnd(out);

                out.println("</main>");
                HtmlTemplate.writePageEnd(out);
            } else {
                HtmlTemplate.writeStatusPage(
                    out,
                    "Student Not Found",
                    true,
                    false,
                    "No Student Found with ID: " + id,
                    "Check the Student ID and try searching again.",
                    "student.html",
                    "Back to Dashboard"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
            HtmlTemplate.writeStatusPage(
                out,
                "Search Error",
                true,
                false,
                "Unable to Search Student",
                HtmlTemplate.escapeHtml(e.getMessage()),
                "student.html",
                "Back to Dashboard"
            );
        }
    }
}

package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;

@WebServlet("/viewstudents")
public class viewStudentsServlet extends HttpServlet {
@Override
protected void doGet(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    response.setContentType("text/html;charset=UTF-8");
    PrintWriter out = response.getWriter();

    try {

        StudentDAO dao = new StudentDAO();

        ResultSet rs = dao.getAllStudents();

        HtmlTemplate.writePageStart(out, "Student Directory", true);
        out.println("<main class=\"container\">");
        out.println("    <div class=\"page-header\">");
        out.println("        <div>");
        out.println("            <h1>Student Directory</h1>");
        out.println("            <p>All registered student records.</p>");
        out.println("        </div>");
        out.println("        <a href=\"student.html\" class=\"btn btn-primary\">&larr; Back to Dashboard</a>");
        out.println("    </div>");

        boolean hasRows = false;
        if (rs != null) {
            while (rs.next()) {
                if (!hasRows) {
                    HtmlTemplate.writeStudentTableStart(out);
                    hasRows = true;
                }
                HtmlTemplate.writeStudentRow(
                    out,
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getInt("marks")
                );
            }
        }

        if (hasRows) {
            HtmlTemplate.writeStudentTableEnd(out);
        } else {
            out.println("    <div class=\"card empty-state\">");
            out.println("        <h2>No Students Found</h2>");
            out.println("        <p>Add a new student from the dashboard to get started.</p>");
            out.println("    </div>");
        }

        out.println("</main>");
        HtmlTemplate.writePageEnd(out);

    } catch (Exception e) {

        e.printStackTrace();

        HtmlTemplate.writeStatusPage(
            out,
            "Error",
            true,
            false,
            "Failed to Load Students",
            HtmlTemplate.escapeHtml(e.getMessage()),
            "student.html",
            "Back to Dashboard"
        );
    }
}
}
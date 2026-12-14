package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/updatestudent")
public class UpdateStudentServlet extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request,
                       HttpServletResponse response)
        throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));
    String name = request.getParameter("name");
    int age = Integer.parseInt(request.getParameter("age"));
    int marks = Integer.parseInt(request.getParameter("marks"));

    StudentDAO dao = new StudentDAO();

    boolean result = dao.updateStudent(id, name, age, marks);

    response.setContentType("text/html;charset=UTF-8");

    if (result) {
        HtmlTemplate.writeStatusPage(
            response.getWriter(),
            "Student Updated",
            true,
            true,
            "Student Updated Successfully!",
            "Updated details for Student ID: <strong>" + id + "</strong> (" + HtmlTemplate.escapeHtml(name) + ").",
            "student.html",
            "Back to Dashboard"
        );
    } else {
        HtmlTemplate.writeStatusPage(
            response.getWriter(),
            "Student Not Found",
            true,
            false,
            "Student ID Not Found!",
            "No student record matched ID <strong>" + id + "</strong>.",
            "student.html",
            "Back to Dashboard"
        );
    }
}
}
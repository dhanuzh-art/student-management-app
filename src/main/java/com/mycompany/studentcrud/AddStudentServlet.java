package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/addstudent")
public class AddStudentServlet extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request,
                       HttpServletResponse response)
        throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));
    String name = request.getParameter("name");
    int age = Integer.parseInt(request.getParameter("age"));
    int marks = Integer.parseInt(request.getParameter("marks"));

    StudentDAO dao = new StudentDAO();

    boolean result = dao.addStudent(id, name, age, marks);

    response.setContentType("text/html;charset=UTF-8");

    if (result) {
        HtmlTemplate.writeStatusPage(
            response.getWriter(),
            "Student Added",
            true,
            true,
            "Student Added Successfully!",
            "Student ID: <strong>" + id + "</strong> &mdash; Name: <strong>" + HtmlTemplate.escapeHtml(name) + "</strong>",
            "student.html",
            "Back to Dashboard"
        );
    } else {
        HtmlTemplate.writeStatusPage(
            response.getWriter(),
            "Add Student Failed",
            true,
            false,
            "Student Add Failed!",
            "Could not register Student ID <strong>" + id + "</strong>. It may already exist.",
            "student.html",
            "Back to Dashboard"
        );
    }
}
}

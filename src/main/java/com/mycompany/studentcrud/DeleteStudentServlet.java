package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/deletestudent")
public class DeleteStudentServlet extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request,
                       HttpServletResponse response)
        throws ServletException, IOException {

    int id = Integer.parseInt(request.getParameter("id"));

    StudentDAO dao = new StudentDAO();

    boolean result = dao.deleteStudent(id);

    response.setContentType("text/html;charset=UTF-8");

    if (result) {
        HtmlTemplate.writeStatusPage(
            response.getWriter(),
            "Student Deleted",
            true,
            true,
            "Student Deleted Successfully!",
            "Removed record for Student ID: <strong>" + id + "</strong>.",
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
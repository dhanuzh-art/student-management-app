package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
@Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    String username = request.getParameter("username");
    String password = request.getParameter("password");

    String sql =
        "SELECT * FROM users WHERE username=? AND password=?";

    response.setContentType("text/html");

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {

request.getSession().setAttribute("username", username);

response.sendRedirect("student.html");
} else {
response.setContentType("text/html;charset=UTF-8");
HtmlTemplate.writeStatusPage(
    response.getWriter(),
    "Login Failed",
    false,
    false,
    "Invalid Username or Password!",
    "Please verify your credentials and try signing in again.",
    "index.html",
    "Back to Login"
);
}
        rs.close();
        ps.close();
        con.close();

    } catch (Exception e) {

       HtmlTemplate.writeStatusPage(
           response.getWriter(),
           "Login Error",
           false,
           false,
           "Unable to Sign In",
           HtmlTemplate.escapeHtml(e.getMessage()),
           "index.html",
           "Back to Login"
       );
}
}
}
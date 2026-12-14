package com.mycompany.studentcrud;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        String rawUsername = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        String username = rawUsername == null ? "" : rawUsername.trim();

        if (username.length() < 3 || password == null || password.length() < 4) {
            HtmlTemplate.writeStatusPage(
                out,
                "Invalid Registration",
                false,
                false,
                "Invalid Input",
                "Username must be at least 3 characters and password at least 4 characters.",
                "register.html",
                "Back to Sign Up"
            );
            return;
        }

        if (!password.equals(confirmPassword)) {
            HtmlTemplate.writeStatusPage(
                out,
                "Password Mismatch",
                false,
                false,
                "Passwords Do Not Match",
                "Please make sure both password fields match and try again.",
                "register.html",
                "Back to Sign Up"
            );
            return;
        }

        String checkSql = "SELECT 1 FROM users WHERE username = ?";
        String insertSql = "INSERT INTO users (username, password) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            if (con == null) {
                HtmlTemplate.writeStatusPage(
                    out,
                    "Database Error",
                    false,
                    false,
                    "Database Unavailable",
                    "Could not connect to the database. Please try again shortly.",
                    "register.html",
                    "Back to Sign Up"
                );
                return;
            }

            try (PreparedStatement checkPs = con.prepareStatement(checkSql)) {
                checkPs.setString(1, username);
                try (ResultSet rs = checkPs.executeQuery()) {
                    if (rs.next()) {
                        HtmlTemplate.writeStatusPage(
                            out,
                            "Username Taken",
                            false,
                            false,
                            "Username Already Exists",
                            "The username <strong>" + HtmlTemplate.escapeHtml(username) + "</strong> is already registered. Choose another username or sign in.",
                            "register.html",
                            "Try Another Username"
                        );
                        return;
                    }
                }
            }

            try (PreparedStatement insertPs = con.prepareStatement(insertSql)) {
                insertPs.setString(1, username);
                insertPs.setString(2, password);
                int rows = insertPs.executeUpdate();

                if (rows > 0) {
                    HtmlTemplate.writeStatusPage(
                        out,
                        "Account Created",
                        false,
                        true,
                        "Account Created Successfully!",
                        "Welcome, <strong>" + HtmlTemplate.escapeHtml(username) + "</strong>! Your account is ready to sign in.",
                        "index.html",
                        "Sign In Now"
                    );
                } else {
                    HtmlTemplate.writeStatusPage(
                        out,
                        "Registration Failed",
                        false,
                        false,
                        "Unable to Create Account",
                        "Please try again.",
                        "register.html",
                        "Back to Sign Up"
                    );
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            HtmlTemplate.writeStatusPage(
                out,
                "Registration Error",
                false,
                false,
                "Registration Error",
                HtmlTemplate.escapeHtml(e.getMessage()),
                "register.html",
                "Back to Sign Up"
            );
        }
    }
}

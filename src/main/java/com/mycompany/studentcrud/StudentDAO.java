package com.mycompany.studentcrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {
// ADD STUDENT
public boolean addStudent(int id, String name, int age, int marks) {

    String sql = "INSERT INTO student(id, name, age, marks) VALUES (?, ?, ?, ?)";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);
        ps.setString(2, name);
        ps.setInt(3, age);
        ps.setInt(4, marks);

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}


// VIEW ALL STUDENTS
public ResultSet getAllStudents() {

    String sql = "SELECT * FROM student";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        return ps.executeQuery();

    } catch (Exception e) {

        e.printStackTrace();
        return null;
    }
}


// UPDATE STUDENT
public boolean updateStudent(int id, String name, int age, int marks) {

    String sql = "UPDATE student SET name=?, age=?, marks=? WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, name);
        ps.setInt(2, age);
        ps.setInt(3, marks);
        ps.setInt(4, id);

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}


// DELETE STUDENT
public boolean deleteStudent(int id) {

    String sql = "DELETE FROM student WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        int rows = ps.executeUpdate();

        ps.close();
        con.close();

        return rows > 0;

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}


// SEARCH STUDENT
public ResultSet searchStudent(int id) {

    String sql = "SELECT * FROM student WHERE id=?";

    try {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, id);

        return ps.executeQuery();

    } catch (Exception e) {

        e.printStackTrace();
        return null;
    }
}
}
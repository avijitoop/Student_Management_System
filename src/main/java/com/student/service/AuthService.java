
package com.student.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

import com.student.DBConnection;
import com.student.model.Student;

public class AuthService {

    // Admin Login
    public boolean loginAdmin(String email, String password)
            throws SQLException {

        String sql = "SELECT password_hash FROM admins WHERE email = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String hash = rs.getString("password_hash");

                    return BCrypt.checkpw(password, hash);
                }
            }
        }

        return false;
    }

    // Student Login
    public Student loginStudent(String studentId, String password)
            throws SQLException {

        String sql = "SELECT * FROM students WHERE student_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    String hash = rs.getString("password_hash");

                    if (hash != null && BCrypt.checkpw(password, hash)) {
                        return new Student(
                                rs.getString("student_id"),
                                rs.getString("name"),
                                rs.getInt("age"),
                                rs.getString("gender"),
                                rs.getString("department"),
                                rs.getString("email"),
                                rs.getString("phone")
                        );
                    }
                }
            }
        }

        return null;
    }
}

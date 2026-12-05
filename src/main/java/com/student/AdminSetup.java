
package com.student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.mindrot.jbcrypt.BCrypt;

public class AdminSetup {

    private static final String ADMIN_EMAIL =
            "avijitdasapon@gmail.com";

    private static final String ADMIN_PASSWORD =
            "123456";

    private static final String STUDENT_PASSWORD =
            "Student@123";

    public static void main(String[] args) {

        try (Connection con = DBConnection.getConnection()) {

            createAdmin(con);
            setupOldStudents(con);

            System.out.println("Setup Completed Successfully!");
            System.out.println("Admin Email: " + ADMIN_EMAIL);
            System.out.println("Student Default Password: "
                    + STUDENT_PASSWORD);

        } catch (Exception e) {
            System.out.println("Setup Failed!");
            e.printStackTrace();
        }
    }

    private static void createAdmin(Connection con)
            throws SQLException {

        String checkSql =
                "SELECT id FROM admins WHERE email = ?";

        try (PreparedStatement check =
                     con.prepareStatement(checkSql)) {

            check.setString(1, ADMIN_EMAIL);

            try (ResultSet rs = check.executeQuery()) {

                if (rs.next()) {
                    System.out.println("Admin already exists.");
                    return;
                }
            }
        }

        String insertSql =
                "INSERT INTO admins (name, email, password_hash) "
                + "VALUES (?, ?, ?)";

        String hash = BCrypt.hashpw(
                ADMIN_PASSWORD,
                BCrypt.gensalt()
        );

        try (PreparedStatement ps =
                     con.prepareStatement(insertSql)) {

            ps.setString(1, "Administrator");
            ps.setString(2, ADMIN_EMAIL);
            ps.setString(3, hash);

            ps.executeUpdate();
        }

        System.out.println("Admin account created.");
    }

    private static void setupOldStudents(Connection con)
            throws SQLException {

        String hash = BCrypt.hashpw(
                STUDENT_PASSWORD,
                BCrypt.gensalt()
        );

        String sql =
                "UPDATE students SET password_hash = ? "
                + "WHERE password_hash IS NULL";

        try (PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setString(1, hash);

            int updated = ps.executeUpdate();

            System.out.println(
                    "Student accounts initialized: " + updated
            );
        }
    }
}

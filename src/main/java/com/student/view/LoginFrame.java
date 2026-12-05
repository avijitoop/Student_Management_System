
package com.student.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.sql.SQLException;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

import com.student.model.Student;
import com.student.service.AuthService;

public class LoginFrame extends JFrame {

    private final AuthService authService = new AuthService();

    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbRole;

    public LoginFrame() {

        setTitle("Student Management System - Login");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "STUDENT MANAGEMENT SYSTEM",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(Color.WHITE);
        title.setOpaque(true);
        title.setBackground(new Color(11, 79, 156));
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 2, 12, 15));

        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 35, 20, 35)
        );

        cmbRole = new JComboBox<>(
                new String[]{"Admin", "Student"}
        );

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        panel.add(new JLabel("Login As:"));
        panel.add(cmbRole);

        panel.add(new JLabel("Email / Student ID:"));
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        panel.add(txtPassword);

        JButton btnLogin = new JButton("Login");
        panel.add(new JLabel());
        panel.add(btnLogin);

        add(panel, BorderLayout.CENTER);

        cmbRole.addActionListener(e -> {
            if ("Admin".equals(cmbRole.getSelectedItem())) {
                txtUsername.setToolTipText("Enter Admin Email");
            } else {
                txtUsername.setToolTipText("Enter Student ID");
            }
            txtUsername.setText("");
            txtPassword.setText("");
        });

        btnLogin.addActionListener(e -> login());
        txtPassword.addActionListener(e -> login());
    }

    private void login() {

        String username = txtUsername.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please enter username and password."
            );
            return;
        }

        try {

            if ("Admin".equals(cmbRole.getSelectedItem())) {

                boolean success =
                        authService.loginAdmin(username, password);

                if (success) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Admin Login Successful!"
                    );

                    StudentDashboard dashboard =
                            new StudentDashboard();

                    dashboard.setLocationRelativeTo(null);
                    dashboard.setVisible(true);

                    dispose();

                } else {
                    showInvalidLogin();
                }

            } else {

                Student student =
                        authService.loginStudent(username, password);

                if (student != null) {

                    JOptionPane.showMessageDialog(
                            this,
                            "Student Login Successful!"
                    );

                    StudentProfileDashboard dashboard =
                            new StudentProfileDashboard(student);

                    dashboard.setVisible(true);

                    dispose();

                } else {
                    showInvalidLogin();
                }
            }

        } catch (SQLException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Database Error: " + ex.getMessage(),
                    "Login Error",
                    JOptionPane.ERROR_MESSAGE
            );

            ex.printStackTrace();
        }
    }

    private void showInvalidLogin() {

        JOptionPane.showMessageDialog(
                this,
                "Invalid Email/Student ID or Password!",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

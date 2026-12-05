
package com.student.view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import com.student.model.Student;

public class StudentProfileDashboard extends JFrame {

    public StudentProfileDashboard(Student student) {

        setTitle("Student Profile");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel(
                "MY STUDENT PROFILE",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(7, 2, 12, 18));

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 35, 25, 35)
        );

        addRow(panel, "Student ID:", student.getStudentId());
        addRow(panel, "Full Name:", student.getName());
        addRow(panel, "Age:", String.valueOf(student.getAge()));
        addRow(panel, "Gender:", student.getGender());
        addRow(panel, "Department:", student.getDepartment());
        addRow(panel, "Email:", student.getEmail());
        addRow(panel, "Phone:", student.getPhone());

        add(panel, BorderLayout.CENTER);
    }

    private void addRow(JPanel panel, String label, String value) {

        JLabel nameLabel = new JLabel(label);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel valueLabel = new JLabel(
                value == null ? "" : value
        );
        valueLabel.setFont(new Font("Arial", Font.PLAIN, 15));

        panel.add(nameLabel);
        panel.add(valueLabel);
    }
}

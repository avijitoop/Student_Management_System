
package com.student;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

import com.student.view.LoginFrame;

public class Main {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(
                UIManager.getSystemLookAndFeelClassName()
            );

        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {

            LoginFrame login = new LoginFrame();

            login.setLocationRelativeTo(null);
            login.setVisible(true);

        });

        System.out.println("Student Management System is running...");
    }
}

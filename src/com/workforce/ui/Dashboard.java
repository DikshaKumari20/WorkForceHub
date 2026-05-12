package com.workforce.ui;

import javax.swing.*;
import java.awt.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.workforce.DBConnection;
import com.workforce.services.CredentialService;
import com.workforce.services.LogService;
import com.workforce.ui.helpers.StyleHelper;

public class Dashboard extends JFrame {

    JLabel totalEmployeeLabel;

    public Dashboard() {

        setTitle("WorkForce Hub");

        setSize(1000, 650);

        setLayout(null);

        setResizable(false);

        // BACKGROUND
        getContentPane().setBackground(
                StyleHelper.backgroundColor()
        );

        // CENTER PANEL
        JPanel panel = new JPanel();

        panel.setLayout(null);

        panel.setBounds(
                330, 50, 340, 520
        );

        panel.setBackground(
                StyleHelper.panelColor()
        );

        panel.setBorder(
                BorderFactory.createCompoundBorder(

                        BorderFactory.createLineBorder(
                                new Color(200,200,200),
                                1,
                                true
                        ),

                        BorderFactory.createEmptyBorder(
                                10,10,10,10
                        )
                )
        );

        add(panel);

        // TITLE
        JLabel title =
                new JLabel("WorkForce Hub");

        title.setFont(
                StyleHelper.titleFont()
        );

        title.setBounds(
                55, 20, 250, 35
        );

        panel.add(title);

        // WELCOME LABEL
        JLabel welcomeLabel =
                new JLabel(

                        "Welcome, "
                                + CredentialService.getUsername()

                );

        welcomeLabel.setFont(
                StyleHelper.normalFont()
        );

        welcomeLabel.setBounds(
                75, 60, 220, 30
        );

        panel.add(welcomeLabel);

        // TOTAL EMPLOYEE LABEL
        totalEmployeeLabel =
                new JLabel();

        totalEmployeeLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        18
                )
        );

        totalEmployeeLabel.setForeground(
                new Color(52, 152, 219)
        );

        totalEmployeeLabel.setBounds(
                70, 100, 250, 30
        );

        panel.add(totalEmployeeLabel);

        // LOAD TOTAL EMPLOYEE
        loadTotalEmployees();

        // ADD BUTTON
        JButton addBtn =
                new JButton("Add Employee");

        addBtn.setBounds(
                70, 150, 200, 45
        );

        addBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(addBtn);

        panel.add(addBtn);

        // VIEW BUTTON
        JButton viewBtn =
                new JButton("View Employees");

        viewBtn.setBounds(
                70, 210, 200, 45
        );

        viewBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(viewBtn);

        panel.add(viewBtn);

        // PASSWORD BUTTON
        JButton passBtn =
                new JButton("Change Password");

        passBtn.setBounds(
                70, 270, 200, 45
        );

        passBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(passBtn);

        panel.add(passBtn);

        // ATTENDANCE BUTTON
        JButton attendanceBtn =
                new JButton("Attendance");

        attendanceBtn.setBounds(
                70, 330, 200, 45
        );

        attendanceBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(attendanceBtn);

        panel.add(attendanceBtn);

        // LOGOUT BUTTON
        JButton logoutBtn =
                new JButton("Logout");

        logoutBtn.setBounds(
                70, 390, 200, 45
        );

        logoutBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(logoutBtn);

        panel.add(logoutBtn);

        // ADD ACTION
        addBtn.addActionListener(e -> {

            new AddEmployeeFrame()
                    .setVisible(true);

        });

        // VIEW ACTION
        viewBtn.addActionListener(e -> {

            new ViewEmployeeFrame()
                    .setVisible(true);

        });

        // PASSWORD ACTION
        passBtn.addActionListener(e -> {

            new ChangePasswordFrame();

        });

        // ATTENDANCE ACTION
        attendanceBtn.addActionListener(e -> {

            new AttendanceFrame();

        });

        // LOGOUT ACTION
        logoutBtn.addActionListener(e -> {

            LogService.addLog(

                    CredentialService.getUsername()
                            + " logged out"

            );

            dispose();

            new LoginFrame();

        });

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setVisible(true);
    }

    // LOAD TOTAL EMPLOYEES
    void loadTotalEmployees() {

        try {

            Connection con =
                    DBConnection.getConnection();

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(

                            "SELECT COUNT(*) FROM employees"

                    );

            if (rs.next()) {

                totalEmployeeLabel.setText(

                        "Total Employees : "
                                + rs.getInt(1)

                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}
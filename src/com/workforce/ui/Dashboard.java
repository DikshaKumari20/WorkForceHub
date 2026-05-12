package com.workforce.ui;

import javax.swing.*;
import java.awt.*;

import com.workforce.services.CredentialService;
import com.workforce.services.LogService;
import com.workforce.ui.helpers.StyleHelper;

public class Dashboard extends JFrame {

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
                330, 80, 340, 440
        );

        panel.setBackground(
                StyleHelper.panelColor()
        );

        add(panel);

        // PANEL BORDER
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
                75, 65, 220, 30
        );

        panel.add(welcomeLabel);

        // ADD BUTTON
        JButton addBtn =
                new JButton("Add Employee");

        addBtn.setBounds(
                70, 130, 200, 45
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
                70, 190, 200, 45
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
                70, 250, 200, 45
        );

        passBtn.setFont(
                StyleHelper.buttonFont()
        );

        StyleHelper.applyHover(passBtn);

        panel.add(passBtn);

        // LOGOUT BUTTON
        JButton logoutBtn =
                new JButton("Logout");

        logoutBtn.setBounds(
                70, 310, 200, 45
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
}